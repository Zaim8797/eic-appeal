
package com.example.eic_appeal.controller;

import com.example.eic_appeal.security.JwtService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class TokenController {

    private final JwtService jwtService;

    @Value("${ehc.client-id}")
    private String expectedClientId;

    @Value("${ehc.client-secret}")
    private String expectedClientSecret;

    public TokenController(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @PostMapping("/token")
    public ResponseEntity<?> generateToken(
            @RequestBody Map<String, String> request) {

        String clientId = request.get("clientId");
        String clientSecret = request.get("clientSecret");

        if (!expectedClientId.equals(clientId) ||
                !expectedClientSecret.equals(clientSecret)) {

            return ResponseEntity.status(401)
                    .body(Map.of("message", "Invalid client credentials"));
        }

        String token = jwtService.generateToken(clientId);

        System.out.println("[EIC] EHC credentials verified.");
        System.out.println("[EIC] JWT generated successfully.");

        return ResponseEntity.ok(Map.of(
                "accessToken", token,
                "tokenType", "Bearer",
                "expiresIn", 3600
        ));
    }
}
