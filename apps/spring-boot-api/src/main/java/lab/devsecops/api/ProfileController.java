package lab.devsecops.api;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProfileController {
    private final List<Profile> profiles = List.of(
        new Profile("1001", "Ada Lovelace", "engineer"),
        new Profile("1002", "Grace Hopper", "architect")
    );

    @GetMapping("/profile/{id}")
    public ResponseEntity<Profile> profile(@PathVariable String id) {
        return profiles.stream()
            .filter(profile -> profile.id().equals(id))
            .findFirst()
            .map(ResponseEntity::ok)
            .orElseGet(() -> ResponseEntity.notFound().build());
    }

    public record Profile(String id, String name, String role) {
    }
}
