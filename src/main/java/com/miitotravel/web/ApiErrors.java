package com.miitotravel.web;

import jakarta.servlet.http.HttpServletRequest;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

@RestControllerAdvice
@RestController
public class ApiErrors implements ErrorController {

    private final Environment environment;
    private final com.miitotravel.config.AppProperties props;

    public ApiErrors(Environment environment, com.miitotravel.config.AppProperties props) {
        this.environment = environment;
        this.props = props;
    }

    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<String> missing(NoResourceFoundException ex) throws Exception {
        return notFoundPage();
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> unhandled(Exception ex) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("message", ex.getMessage());
        boolean production = "production".equalsIgnoreCase(System.getenv("NODE_ENV"))
                || environment.matchesProfiles("production");
        if (production) {
            body.put("stack", "🥞");
        } else {
            StringWriter writer = new StringWriter();
            ex.printStackTrace(new PrintWriter(writer));
            body.put("stack", writer.toString());
        }
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
    }

    @RequestMapping("/error")
    public ResponseEntity<?> error(HttpServletRequest request) throws Exception {
        Object status = request.getAttribute("jakarta.servlet.error.status_code");
        Object uri = request.getAttribute("jakarta.servlet.error.request_uri");
        int code = status instanceof Integer integer ? integer : 500;
        String path = uri == null ? "" : uri.toString();
        if (path.startsWith("/api/")) {
            Map<String, Object> body = new LinkedHashMap<>();
            body.put("message", code == 404 ? "Not Found - " + path : "Request failed");
            body.put("stack", "🥞");
            return ResponseEntity.status(code).body(body);
        }
        if (code == 404) {
            return notFoundPage();
        }
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("message", "Request failed");
        return ResponseEntity.status(code).body(body);
    }

    private ResponseEntity<String> notFoundPage() throws Exception {
        Path page = props.views().resolve("404.html");
        String html = Files.exists(page) ? Files.readString(page) : "Not Found";
        return ResponseEntity.status(HttpStatus.NOT_FOUND).contentType(MediaType.TEXT_HTML).body(html);
    }
}
