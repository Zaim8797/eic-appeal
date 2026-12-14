
package com.example.eic_appeal.controller;

import com.example.eic_appeal.security.JwtService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class TokenController {

    private final JwtService jwtService;

    public TokenController(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @PostMapping("/token")
    public ResponseEntity<?> generateToken(
            @RequestBody Map<String, String> request) {

        String clientId = request.get("clientId");
        String clientSecret = request.get("clientSecret");

        // Temporary R&D credentials
        if (!"ehc-system".equals(clientId) ||
                !"ehc-secret-123".equals(clientSecret)) {

            return ResponseEntity.status(401)
                    .body(Map.of("message", "Invalid client credentials"));
        }

        String token = jwtService.generateToken(clientId);

        return ResponseEntity.ok(Map.of(
                "accessToken", token,
                "tokenType", "Bearer",
                "expiresIn", 3600
        ));
    }
}
