package com.miitotravel.common;

import com.github.jknack.handlebars.Handlebars;
import com.miitotravel.config.AppProperties;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class TemplateService {

    private final AppProperties props;
    private final Handlebars handlebars = new Handlebars();

    public TemplateService(AppProperties props) {
        this.props = props;
    }

    public String render(String fileName, Map<String, ?> params) {
        try {
            Path file = props.templates().resolve(fileName);
            String source = Files.readString(file, StandardCharsets.UTF_8);
            return handlebars.compileInline(source).apply(params);
        } catch (Exception ex) {
            throw new IllegalStateException(ex.getMessage(), ex);
        }
    }
}
