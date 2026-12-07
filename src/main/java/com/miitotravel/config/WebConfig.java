package com.miitotravel.config;

import java.nio.file.Files;
import java.nio.file.Path;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    private final AppProperties props;

    public WebConfig(AppProperties props) {
        this.props = props;
    }

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOriginPatterns("*")
                .allowedMethods("*")
                .allowedHeaders("*");
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        Path uploads = props.uploads();
        Path views = props.views();
        try {
            Files.createDirectories(uploads);
        } catch (Exception ignored) {
            // Static uploads are created on demand by the same paths the Node app used.
        }
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations(uploads.toUri().toString());
        registry.addResourceHandler("/**")
                .addResourceLocations(views.toUri().toString());
    }
}
