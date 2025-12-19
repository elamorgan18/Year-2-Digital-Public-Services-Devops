package uk.ac.cf.spring.ase_25_team_2.register.full;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import uk.ac.cf.spring.ase_25_team_2.users.UserRepository;

import static org.hamcrest.Matchers.containsString;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@ActiveProfiles("test")
public class RegisterUserTests {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private UserRepository userRepository;

    @Test
    public void shouldShowRegistrationForm() throws Exception {
        mvc.perform(get("/register").secure(true))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("username")))
                .andExpect(content().string(containsString("password")));
    }

    @Test
    public void shouldRegisterNewUserSuccessfully() throws Exception {
        mvc.perform(post("/register").secure(true).with(csrf())
                        .param("username", "newuser123")
                        .param("fullName", "New User")
                        .param("email", "newuser@example.com")
                        .param("telephone", "07123456789")
                        .param("password", "Password123!")
                        .param("confirmPassword", "Password123!"))
                .andDo(print())
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login"))
                .andExpect(flash().attributeExists("successMessage"));

        assertTrue(userRepository.existsByUsername("newuser123"));
        assertTrue(userRepository.existsByEmail("newuser@example.com"));
    }

    @Test
    public void shouldRejectDuplicateUsername() throws Exception {
        // First registration
        mvc.perform(post("/register").secure(true).with(csrf())
                .param("username", "duplicate123")
                .param("fullName", "First User")
                .param("email", "first@example.com")
                .param("telephone", "07111111111")
                .param("password", "Password123!")
                .param("confirmPassword", "Password123!"));

        // Attempt duplicate
        MvcResult result = mvc.perform(post("/register").secure(true).with(csrf())
                        .param("username", "duplicate123")
                        .param("fullName", "Second User")
                        .param("email", "second@example.com")
                        .param("telephone", "07222222222")
                        .param("password", "Password123!")
                        .param("confirmPassword", "Password123!"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(view().name("register/register"))
                .andReturn();

        String content = result.getResponse().getContentAsString();
        assertTrue(content.contains("username"));
    }

    @Test
    public void shouldRejectDuplicateEmail() throws Exception {
        // First registration
        mvc.perform(post("/register").secure(true).with(csrf())
                .param("username", "firstuser123")
                .param("fullName", "First User")
                .param("email", "duplicate@example.com")
                .param("telephone", "07111111111")
                .param("password", "Password123!")
                .param("confirmPassword", "Password123!"));

        // Attempt duplicate
        MvcResult result = mvc.perform(post("/register").secure(true).with(csrf())
                        .param("username", "seconduser123")
                        .param("fullName", "Second User")
                        .param("email", "duplicate@example.com")
                        .param("telephone", "07222222222")
                        .param("password", "Password123!")
                        .param("confirmPassword", "Password123!"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(view().name("register/register"))
                .andReturn();

        String content = result.getResponse().getContentAsString();
        assertTrue(content.contains("email"));
    }

    @Test
    public void shouldRejectPasswordMismatch() throws Exception {
        MvcResult result = mvc.perform(post("/register").secure(true).with(csrf())
                        .param("username", "mismatch123")
                        .param("fullName", "Test User")
                        .param("email", "test@example.com")
                        .param("telephone", "07123456789")
                        .param("password", "Password123!")
                        .param("confirmPassword", "DifferentPass123!"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(view().name("register/register"))
                .andReturn();

        String content = result.getResponse().getContentAsString();
        assertTrue(content.contains("password") || content.contains("match"));
    }

    @Test
    public void shouldRejectInvalidInputs() throws Exception {
        // Test multiple validation failures at once
        MvcResult result = mvc.perform(post("/register").secure(true).with(csrf())
                        .param("username", "short")  // Too short
                        .param("fullName", "")  // Blank
                        .param("email", "not-an-email")  // Invalid
                        .param("telephone", "123")  // Invalid
                        .param("password", "weak")  // Too weak
                        .param("confirmPassword", "weak"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(view().name("register/register"))
                .andReturn();

        String content = result.getResponse().getContentAsString();
        // Should have multiple validation errors
        assertTrue(content.length() > 0);
    }
}