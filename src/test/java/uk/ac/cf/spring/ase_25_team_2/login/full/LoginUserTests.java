package uk.ac.cf.spring.ase_25_team_2.login.full;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestBuilders.formLogin;
import static org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.authenticated;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class LoginUserTests {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private MockMvc mvc;

    @Test
    public void shouldLoginSuccessfullyWithValidCredentials() throws Exception {

        jdbcTemplate.update("""
            INSERT INTO users (username, password, email, fullName, telephone)
            VALUES (?, ?, ?, ?, ?)
            """,
                "valid_user",
                passwordEncoder.encode("mypassword"),
                "Email@google.com",
                "Valid User",
                "07123456789"
        );

        jdbcTemplate.update("INSERT INTO roles (name) VALUES (?)", "ROLE_USER");

        jdbcTemplate.update("""
            INSERT INTO users_roles (user_id, role_id)
            VALUES ((SELECT id FROM users WHERE username = ?),
                    (SELECT id FROM roles WHERE name = ?))
            """,
                "valid_user",
                "ROLE_USER"
        );

        mvc.perform(formLogin("/login")
                        .user("username", "valid_user")
                        .password("password", "mypassword"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/journal"))
                .andExpect(authenticated().withUsername("valid_user"));
    }


}
