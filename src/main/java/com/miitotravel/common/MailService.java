package com.miitotravel.common;

import com.miitotravel.domain.Setting;
import com.sendgrid.Method;
import com.sendgrid.Request;
import com.sendgrid.SendGrid;
import com.sendgrid.helpers.mail.Mail;
import com.sendgrid.helpers.mail.objects.Content;
import com.sendgrid.helpers.mail.objects.Email;
import org.springframework.stereotype.Service;

@Service
public class MailService {

    public void send(Setting setting, String to, String subject, String html) {
        String apiKey = firstNonBlank(
                setting == null ? null : setting.SENDGRID_API_KEY, System.getenv("SENDGRID_API_KEY"));
        String from = firstNonBlank(
                setting == null ? null : setting.SENDGRID_USER, System.getenv("SENDGRID_USER"));
        if (apiKey == null || from == null || to == null || to.isBlank()) {
            throw new IllegalStateException("SendGrid is not configured.");
        }
        Mail mail = new Mail(new Email(from), subject, new Email(to), new Content("text/html", html));
        try {
            Request request = new Request();
            request.setMethod(Method.POST);
            request.setEndpoint("mail/send");
            request.setBody(mail.build());
            SendGrid client = new SendGrid(apiKey);
            client.api(request);
        } catch (Exception ex) {
            throw new IllegalStateException(ex.getMessage(), ex);
        }
    }

    private String firstNonBlank(String primary, String fallback) {
        if (primary != null && !primary.isBlank()) {
            return primary;
        }
        if (fallback != null && !fallback.isBlank()) {
            return fallback;
        }
        return null;
    }
}
