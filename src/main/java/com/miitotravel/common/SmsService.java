package com.miitotravel.common;

import com.miitotravel.domain.Setting;
import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import org.springframework.stereotype.Service;

@Service
public class SmsService {

    public void send(Setting setting, String to, String body) {
        String sid = firstNonBlank(
                setting == null ? null : setting.TWILIO_API_KEY, System.getenv("TWILIO_API_KEY"));
        String secret = firstNonBlank(
                setting == null ? null : setting.TWILIO_API_SECRET_KEY,
                System.getenv("TWILIO_API_SECRET_KEY"));
        String from = firstNonBlank(
                setting == null ? null : setting.TWILIO_PHONE, System.getenv("TWILIO_PHONE"));
        if (sid == null || secret == null || from == null) {
            throw new IllegalStateException("Twilio is not configured.");
        }
        Twilio.init(sid, secret);
        Message.creator(new PhoneNumber(to), new PhoneNumber(from), body).create();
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
