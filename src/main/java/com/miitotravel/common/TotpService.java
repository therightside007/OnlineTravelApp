package com.miitotravel.common;

import dev.samstevens.totp.code.DefaultCodeGenerator;
import dev.samstevens.totp.code.DefaultCodeVerifier;
import dev.samstevens.totp.code.HashingAlgorithm;
import dev.samstevens.totp.secret.DefaultSecretGenerator;
import dev.samstevens.totp.time.SystemTimeProvider;
import org.springframework.stereotype.Service;

@Service
public class TotpService {

    private final DefaultSecretGenerator secrets = new DefaultSecretGenerator(32);
    private final DefaultCodeVerifier verifier =
            new DefaultCodeVerifier(new DefaultCodeGenerator(HashingAlgorithm.SHA1, 6), new SystemTimeProvider());

    public TotpService() {
        verifier.setAllowedTimePeriodDiscrepancy(0);
    }

    public String secret() {
        return secrets.generate();
    }

    public String otpAuthUrl(String secret) {
        return "otpauth://totp/SecretKey?secret=" + secret;
    }

    public boolean verify(String secret, String code) {
        if (secret == null || secret.isBlank() || code == null || code.isBlank()) {
            return false;
        }
        return verifier.isValidCode(secret, code.trim());
    }
}
