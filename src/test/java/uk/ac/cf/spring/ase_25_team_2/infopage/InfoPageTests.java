package uk.ac.cf.spring.ase_25_team_2.infopage;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import uk.ac.cf.spring.ase_25_team_2.users.User;
import uk.ac.cf.spring.ase_25_team_2.users.UserRepository;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@DisplayName("InfoPage Tests")
@ActiveProfiles("test")
public class InfoPageTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;


    private static final String TEST_USERNAME = "infopage_testuser";
    private static final String TEST_EMAIL = "infopage@test.com";
    private static final String TEST_PHONE = "07123456789";
    private static final String TEST_NAME = "Info Page Tester";

    @BeforeEach
    void setUp() {
        // Clean up: Delete test user if exists
        User existing = userRepository.findUserByUsername(TEST_USERNAME);
        if (existing != null) {
            userRepository.delete(existing);
        }

        // Create test user
        User user = new User();
        user.setUsername(TEST_USERNAME);
        user.setPassword(passwordEncoder.encode("OldPassword123!"));
        user.setEmail(TEST_EMAIL);
        user.setFullName(TEST_NAME);
        user.setTelephone(TEST_PHONE);
        userRepository.save(user);
    }

    @Test
    @WithMockUser(username = TEST_USERNAME, roles = "USER")
    @DisplayName("Should display user info when GET /personal-details with authenticated user")
    void shouldDisplayUserInfoWhenAuthenticated() throws Exception {
        mockMvc.perform(get("/personal-details").secure(true))
                .andExpect(status().isOk())
                .andExpect(view().name("info-page/info"))
                .andExpect(model().attribute("name", TEST_NAME))
                .andExpect(model().attribute("email", TEST_EMAIL))
                .andExpect(model().attribute("phone", TEST_PHONE));
    }

    @Test
    @DisplayName("Should redirect to login when GET /personal-details without authentication")
    void shouldRedirectToLoginWhenUnauthenticated() throws Exception {
        mockMvc.perform(get("/personal-details").secure(true))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrlPattern("**/login"));
    }

    @Test
    @WithMockUser(username = TEST_USERNAME, roles = "USER")
    @DisplayName("Should update user info when POST with valid data")
    void shouldUpdateUserInfoWithValidData() throws Exception {
        String newName = "Updated Name";
        String newEmail = "updated@test.com";
        String newPhone = "07987654321";

        mockMvc.perform(post("/personal-details/submit").secure(true).with(csrf())
                .param("name", newName)
                .param("email", newEmail)
                .param("phone", newPhone))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/personal-details"));

        // Verify the user was updated in the database
        User updatedUser = userRepository.findUserByUsername(TEST_USERNAME);
        assert updatedUser.getFullName().equals(newName);
        assert updatedUser.getEmail().equals(newEmail);
        assert updatedUser.getTelephone().equals(newPhone);
    }

    @Test
    @WithMockUser(username = TEST_USERNAME, roles = "USER")
    @DisplayName("Should show error when POST with invalid email format")
    void shouldShowErrorWithInvalidEmail() throws Exception {
        mockMvc.perform(post("/personal-details/submit").secure(true).with(csrf())
                        .param("name", "Valid Name")
                .param("email", "invalid-email")
                .param("phone", TEST_PHONE))
                .andExpect(status().isOk())
                .andExpect(view().name("info-page/info"))
                .andExpect(model().attributeExists("error"))
                .andExpect(model().attribute("error",
                    containsString("Please provide valid Name, Email and UK phone number")));
    }

    @Test
    @WithMockUser(username = TEST_USERNAME, roles = "USER")
    @DisplayName("Should change password successfully when current password is correct")
    void shouldChangePasswordWithCorrectCurrentPassword() throws Exception {
        mockMvc.perform(post("/personal-details/change-password").secure(true).with(csrf())
                .param("currentPassword", "OldPassword123!")
                .param("newPassword", "NewPassword123!")
                .param("confirmNewPassword", "NewPassword123!"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/personal-details"));

        // Verify the password was changed
        User updatedUser = userRepository.findUserByUsername(TEST_USERNAME);
        assert passwordEncoder.matches("NewPassword123!", updatedUser.getPassword());
        assert !passwordEncoder.matches("OldPassword123!", updatedUser.getPassword());
    }

    @Test
    @WithMockUser(username = TEST_USERNAME, roles = "USER")
    @DisplayName("Should show error when current password is incorrect")
    void shouldShowErrorWithIncorrectCurrentPassword() throws Exception {
        mockMvc.perform(post("/personal-details/change-password").secure(true).with(csrf())
                .param("currentPassword", "WrongPassword123!")
                .param("newPassword", "NewPassword123!")
                .param("confirmNewPassword", "NewPassword123!"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/personal-details"));

        // Verify the password was NOT changed
        User user = userRepository.findUserByUsername(TEST_USERNAME);
        assert passwordEncoder.matches("OldPassword123!", user.getPassword());
    }
}
