
package com.example.eic_appeal.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Service
public class JwtService {

    private final String secret =
            "EIC-RND-Secret-Key-For-JWT-Generation-2026";

    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(
                secret.getBytes(StandardCharsets.UTF_8)
        );
    }

    public String generateToken(String clientId) {

        long currentTime = System.currentTimeMillis();

        return Jwts.builder()
                .subject(clientId)
                .issuedAt(new Date(currentTime))
                .expiration(new Date(currentTime + 3600000))
                .signWith(getSigningKey())
                .compact();
    }


    public void validateToken(String token) {
        Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token);
    }

}
