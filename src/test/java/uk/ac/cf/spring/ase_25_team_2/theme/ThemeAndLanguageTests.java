package uk.ac.cf.spring.ase_25_team_2.theme;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import uk.ac.cf.spring.ase_25_team_2.users.User;
import uk.ac.cf.spring.ase_25_team_2.users.UserRepository;
import uk.ac.cf.spring.ase_25_team_2.users.UserService;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class ThemeAndLanguageTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserService userService;

    private static final String TEST_USERNAME = "testuser_theme";

    @BeforeEach
    void setUp() {
        // Clean up and create a fresh test user before each test
        User existing = userRepository.findUserByUsername(TEST_USERNAME);
        if (existing != null) {
            userRepository.delete(existing);
        }

        // Create a default user (Light Mode, No High Contrast, English)
        User user = new User();
        user.setUsername(TEST_USERNAME);
        user.setPassword("Password123!");
        user.setEmail("theme@test.com");
        user.setFullName("Theme Tester");
        user.setTelephone("07123456789");
        user.setTheme("light");
        user.setHighContrast(false);
        user.setLanguage("en");
        userRepository.save(user);
    }

    // --- 1. TEST DARK MODE ---

    @Test
    @WithMockUser(username = TEST_USERNAME, roles = "USER")
    void shouldSaveDarkModePreference() throws Exception {
        // Act: Send a POST request to toggle to 'dark'
        mockMvc.perform(post("/api/theme").secure(true).with(csrf())
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                        .param("theme", "dark"))
                .andExpect(status().isOk());

        // Assert: Check Database
        User updatedUser = userRepository.findUserByUsername(TEST_USERNAME);
        assertEquals("dark", updatedUser.getTheme(), "Database should have updated to dark mode");
    }

    @Test
    @WithMockUser(username = TEST_USERNAME, roles = "USER")
    void shouldInjectDarkModeIntoHtml() throws Exception {
        // Arrange: Set user to dark mode manually first
        userService.updateUserTheme(TEST_USERNAME, "dark");

        // Act: Request the homepage
        mockMvc.perform(get("/homepage").secure(true).with(csrf()))
                .andExpect(status().isOk())
                // Assert: The GlobalControllerAdvice should inject the theme
                .andExpect(model().attribute("userTheme", "dark"))
                // Assert: The HTML tag should contain data-bs-theme="dark"
                .andExpect(content().string(org.hamcrest.Matchers.containsString("data-bs-theme=\"dark\"")));
    }

    // --- 2. TEST HIGH CONTRAST MODE ---

    @Test
    @WithMockUser(username = TEST_USERNAME, roles = "USER")
    void shouldSaveHighContrastPreference() throws Exception {
        // Act: Send a POST request to enable high contrast
        mockMvc.perform(post("/api/high-contrast").secure(true).with(csrf())
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                        .param("enabled", "true"))
                .andExpect(status().isOk());

        // Assert: Check Database
        User updatedUser = userRepository.findUserByUsername(TEST_USERNAME);
        assertTrue(updatedUser.getHighContrast(), "Database should have high contrast enabled");
    }

    @Test
    @WithMockUser(username = TEST_USERNAME, roles = "USER")
    void shouldInjectHighContrastIntoHtml() throws Exception {
        // Arrange: Enable high contrast
        userService.updateUserHighContrast(TEST_USERNAME, true);

        // Act: Request the homepage
        mockMvc.perform(get("/homepage").secure(true).with(csrf()))
                .andExpect(status().isOk())
                // Assert: Model attribute
                .andExpect(model().attribute("userHighContrast", true))
                // Assert: HTML tag attribute
                .andExpect(content().string(org.hamcrest.Matchers.containsString("data-high-contrast=\"true\"")));
    }

    // --- 3. TEST LANGUAGE PREFERENCE ---

    @Test
    @WithMockUser(username = TEST_USERNAME, roles = "USER")
    void shouldSaveLanguagePreference() throws Exception {
        // Act: Change language to Welsh
        mockMvc.perform(post("/api/language").secure(true).with(csrf())
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                        .param("lang", "cy"))
                .andExpect(status().isOk());

        // Assert: Check Database
        User updatedUser = userRepository.findUserByUsername(TEST_USERNAME);
        assertEquals("cy", updatedUser.getLanguage(), "Database should have updated to Welsh (cy)");
    }

    // --- 4. TEST MUTUAL EXCLUSIVITY (Optional, but good practice) ---
    // Since mutual exclusivity is currently handled in JavaScript (Frontend),
    // these Backend tests verify that the backend *accepts* the changes,
    // but the actual "turning off one when the other is clicked" logic
    // resides in theme.js. However, we can test that we can store them independently.
}
