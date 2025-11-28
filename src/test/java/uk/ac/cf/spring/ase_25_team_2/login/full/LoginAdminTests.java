package uk.ac.cf.spring.ase_25_team_2.login.full;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestBuilders.formLogin;
import static org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.authenticated;
import static org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.unauthenticated;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class LoginAdminTests {

    @Autowired
    private MockMvc mvc;

    @Test
    public void shouldLoginAdminSuccessfully() throws Exception {

        mvc.perform(formLogin("/login")
                        .user("username", "adminuser")
                        .password("password", "admin"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/admin/homepage"))
                .andExpect(authenticated().withUsername("adminuser"));
    }

    @Test
    public void shouldFailAdminLoginWithWrongCredentials() throws Exception {

        mvc.perform(formLogin("/login")
                        .user("username", "wrongadmin")
                        .password("password", "badpass"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login?error"))
                .andExpect(unauthenticated());
    }

    @Test
    public void shouldShowErrorMessageForAdminAfterFailedLogin() throws Exception {

        mvc.perform(formLogin("/login")
                        .user("username", "wrongadmin")
                        .password("password", "badpass"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login?error"))
                .andExpect(unauthenticated());

        mvc.perform(get("/login?error"))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Invalid username or password")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("login-invalid-error")));
    }
}
