package uk.ac.cf.spring.ase_25_team_2.login.full;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestBuilders.formLogin;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.authenticated;
import static org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.unauthenticated;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;



@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class LoginUserTests {


    @Autowired
    private MockMvc mvc;

    @Test
    public void shouldLoginSuccessfullyWithValidCredentials() throws Exception {

        mvc.perform(post("/login")
                        .param("username", "robbie11")
                        .param("password", "user").secure(true).with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/homepage"))
                .andExpect(authenticated().withUsername("robbie11"));
    }

    @Test
    public void shouldNotLoginWithInvalidCredentials() throws Exception {

        mvc.perform(post("/login")
                        .param("username", "wrong_user")
                        .param("password", "wrongpassword").secure(true).with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login?error"))
                .andExpect(unauthenticated());
    }

    @Test
    public void shouldShowErrorMessageOnFailedLogin() throws Exception {

        // Perform invalid login attempt
        mvc.perform(post("/login")
                        .param("username", "wrong_user")
                        .param("password", "wrongpassword").secure(true).with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login?error"))
                .andExpect(unauthenticated());

        // Verify error message is present when loading page with ?error
        mvc.perform(get("/login?error").secure(true).with(csrf()))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("login-invalid-error")))
                .andExpect(content().string(containsString("Invalid username or password")));
    }





}
