package com.miitotravel.common;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.miitotravel.config.AppProperties;
import java.util.Date;
import org.springframework.stereotype.Service;

@Service
public class JwtService {

    private final Algorithm algorithm;
    private final long expirationMs;

    public JwtService(AppProperties props) {
        this.algorithm = Algorithm.HMAC256(props.getJwtSecret());
        this.expirationMs = props.getJwtExpirationMs();
    }

    public String sign(String userId, String email, String role) {
        Date now = new Date();
        return JWT.create()
                .withClaim("user_id", userId)
                .withClaim("email", email)
                .withClaim("role", role)
                .withIssuedAt(now)
                .withExpiresAt(new Date(now.getTime() + expirationMs))
                .sign(algorithm);
    }

    public DecodedJWT verify(String token) {
        if (token == null || token.isBlank()) {
            throw new IllegalArgumentException("Missing token");
        }
        String raw = token.startsWith("Bearer ") ? token.substring(7).trim() : token.trim();
        return JWT.require(algorithm).build().verify(raw);
    }
}
