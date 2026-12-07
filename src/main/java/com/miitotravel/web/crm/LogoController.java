package com.miitotravel.web.crm;

import com.miitotravel.common.MongoSupport;
import com.miitotravel.common.Responses;
import com.miitotravel.config.AppProperties;
import com.miitotravel.domain.Logo;
import jakarta.servlet.http.HttpServletRequest;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;

@RestController
@RequestMapping("/api/v1/crms/logos")
public class LogoController {

    private final MongoSupport mongo;
    private final AppProperties props;

    public LogoController(MongoSupport mongo, AppProperties props) {
        this.mongo = mongo;
        this.props = props;
    }

    @PostMapping
    public Object create(HttpServletRequest request) {
        try {
            if (!(request instanceof MultipartHttpServletRequest multipart)) {
                throw new IllegalStateException("Cannot read properties of undefined (reading 'filename')");
            }
            MultipartFile file = multipart.getFile("logo");
            if (file == null) {
                throw new IllegalStateException("Cannot read properties of undefined (reading 'filename')");
            }
            String type = multipart.getParameter("type");
            Logo logo = mongo.findOne(Logo.class, Query.query(Criteria.where("type").is(type)));
            if (logo != null) {
                deleteStored(logo.image);
                mongo.deleteById(Logo.class, logo.id);
            }
            String filename = System.currentTimeMillis() + extension(file.getOriginalFilename());
            Path dir = props.uploads().resolve("logos");
            Files.createDirectories(dir);
            try (InputStream in = file.getInputStream()) {
                Files.copy(in, dir.resolve(filename), StandardCopyOption.REPLACE_EXISTING);
            }
            Map<String, Object> data = new LinkedHashMap<>();
            data.put("type", type);
            data.put("image", filename);
            mongo.create(Logo.class, data);
            return Responses.ok("Successfully uploaded.");
        } catch (Exception err) {
            return Responses.fail(err.getMessage());
        }
    }

    @GetMapping
    public Object fetch() {
        return mongo.findAll(Logo.class);
    }

    @GetMapping("/{type}")
    public Object fetchByType(@PathVariable String type) {
        return mongo.findOne(Logo.class, Query.query(Criteria.where("type").is(type)));
    }

    @DeleteMapping("/{type}")
    public Object remove(@PathVariable String type) {
        try {
            Logo logo = mongo.findOne(Logo.class, Query.query(Criteria.where("type").is(type)));
            if (logo != null) {
                deleteStored(logo.image);
                mongo.deleteById(Logo.class, logo.id);
                return Responses.ok("Successfully deleted.");
            }
            return Responses.fail("Please upload a logo.");
        } catch (Exception err) {
            return Responses.fail(err.getMessage());
        }
    }

    private void deleteStored(String image) throws Exception {
        if (image == null || image.isEmpty()) {
            return;
        }
        Path file = props.uploads().resolve("logos").resolve(image);
        if (Files.exists(file)) {
            Files.delete(file);
        }
    }

    private String extension(String name) {
        if (name == null) {
            return "";
        }
        int slash = Math.max(name.lastIndexOf('/'), name.lastIndexOf('\\'));
        String base = slash >= 0 ? name.substring(slash + 1) : name;
        int dot = base.lastIndexOf('.');
        if (dot <= 0) {
            return "";
        }
        return base.substring(dot);
    }
}
