package com.miitotravel.web;

import com.miitotravel.common.PasswordService;
import com.miitotravel.domain.Setting;
import com.miitotravel.repo.SettingRepository;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class RootApiController {

    private final SettingRepository settings;
    private final PasswordService passwords;

    public RootApiController(SettingRepository settings, PasswordService passwords) {
        this.settings = settings;
        this.passwords = passwords;
    }

    @GetMapping("/fetch-visible-header")
    public Object fetchVisibleHeader() {
        Setting setting = settings.findAll().stream().findFirst().orElse(null);
        return setting == null ? null : setting.VISIBLE_HEADER_FOOTER;
    }

    @GetMapping("/get-pwd")
    public String getPwd() {
        return passwords.hash("admin123!@#");
    }
}
