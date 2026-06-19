package lab.devsecops.config;

import org.springframework.stereotype.Component;

@Component
public class LabSecurityProperties {
    // Lab-only placeholder. This is fake and exists so scanners and learners have a safe target.
    private final String labOnlyApiToken = "LAB_ONLY_FAKE_TOKEN_CHANGE_ME";
    private final String username = "devsecops";
    private final String password = "lab-password";

    public String labOnlyApiToken() {
        return labOnlyApiToken;
    }

    public String username() {
        return username;
    }

    public String password() {
        return password;
    }
}
