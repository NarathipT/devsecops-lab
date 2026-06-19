package lab.devsecops.api;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class ApiControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void healthReturnsServiceStatus() throws Exception {
        mockMvc.perform(get("/health"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.status").value("ok"))
            .andExpect(jsonPath("$.service").value("spring-boot-api"));
    }

    @Test
    void profileReturnsKnownUser() throws Exception {
        mockMvc.perform(get("/profile/1001"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value("1001"))
            .andExpect(jsonPath("$.name").value("Ada Lovelace"))
            .andExpect(jsonPath("$.role").value("engineer"));
    }

    @Test
    void loginReturnsLabTokenForDemoCredentials() throws Exception {
        mockMvc.perform(post("/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"username\":\"devsecops\",\"password\":\"lab-password\"}"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.token").value("lab-session-token"))
            .andExpect(jsonPath("$.user").value("devsecops"));
    }

    @Test
    void loginRejectsInvalidCredentials() throws Exception {
        mockMvc.perform(post("/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"username\":\"devsecops\",\"password\":\"wrong\"}"))
            .andExpect(status().isUnauthorized())
            .andExpect(content().json("{\"error\":\"invalid_credentials\"}"));
    }
}
