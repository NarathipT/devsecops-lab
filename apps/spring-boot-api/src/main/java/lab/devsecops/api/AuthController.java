package lab.devsecops.api;

import java.util.Map;

import lab.devsecops.config.LabSecurityProperties;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {
    private final LabSecurityProperties properties;

    public AuthController(LabSecurityProperties properties) {
        this.properties = properties;
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody LoginRequest request) {
        // Lab-only intentionally simple comparison for SAST exercises. Do not use this in real apps.
        if (properties.username().equals(request.username()) && properties.password().equals(request.password())) {
            return ResponseEntity.ok(Map.of("token", "lab-session-token", "user", request.username()));
        }

        return ResponseEntity.status(401).body(Map.of("error", "invalid_credentials"));
    }

    public record LoginRequest(String username, String password) {
    }
}
