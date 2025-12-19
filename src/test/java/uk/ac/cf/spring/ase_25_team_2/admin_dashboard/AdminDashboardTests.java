package uk.ac.cf.spring.ase_25_team_2.admin_dashboard;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import uk.ac.cf.spring.ase_25_team_2.users.UserRepository;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@ActiveProfiles("test")
public class AdminDashboardTests {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private UserRepository userRepository;

    @Test
    @WithMockUser(username = "adminuser", roles = "ADMIN")
    public void shouldShowAdminHomepage() throws Exception {
        MvcResult result = mvc.perform(get("/admin/homepage").secure(true))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        String content = result.getResponse().getContentAsString();
        assertTrue(content.contains("Admin Dashboard"));
        assertTrue(content.contains("Filter users"));
        assertTrue(content.contains("Total users"));
    }

    @Test
    @WithMockUser(username = "robbie11", roles = "USER")
    public void shouldDenyAccessToNonAdmin() throws Exception {
        mvc.perform(get("/admin/homepage").secure(true))
                .andExpect(status().is3xxRedirection());
    }

    @Test
    @WithMockUser(username = "adminuser", roles = "ADMIN")
    public void shouldFilterUsersBySearchTerm() throws Exception {
        MvcResult result = mvc.perform(get("/admin/homepage?search=robbie").secure(true))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        String content = result.getResponse().getContentAsString();
        assertTrue(content.contains("Rob Bryan"));
        assertFalse(content.contains("User One")); // sanity check
    }

    @Test
    @WithMockUser(username = "adminuser", roles = "ADMIN")
    public void shouldFilterUsersByRole() throws Exception {
        MvcResult result = mvc.perform(get("/admin/homepage?role=ROLE_MANAGER").secure(true))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        String content = result.getResponse().getContentAsString();
        assertTrue(content.contains("Team Manager 1"));
        assertFalse(content.contains("Rob Bryan"));
    }

    @Test
    @WithMockUser(username = "adminuser", roles = "ADMIN")
    public void shouldFilterUsersByTeam() throws Exception {
        MvcResult result = mvc.perform(get("/admin/homepage?team=1").secure(true))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        String content = result.getResponse().getContentAsString();
        assertTrue(content.contains("User One"));
        assertTrue(content.contains("User Two"));
        assertFalse(content.contains("User Three"));
    }

    @Test
    @WithMockUser(username = "adminuser", roles = "ADMIN")
    @Disabled("this needs fixing for H2")
    public void shouldUpdateUserRole() throws Exception {
        mvc.perform(post("/admin/users/update-role").secure(true).with(csrf())
                        .param("username", "robbie11")
                        .param("authority", "ROLE_MANAGER"))
                .andExpect(status().is3xxRedirection());

        String updatedRole = userRepository.findAuthorityByUsername("robbie11");
        assertEquals("ROLE_MANAGER", updatedRole);
    }

    @Test
    @WithMockUser(username = "adminuser", roles = "ADMIN")
    @Disabled("this needs fixing for H2")
    public void shouldPromoteManagerToAdmin() throws Exception {
        mvc.perform(post("/admin/users/promote-manager").secure(true).with(csrf())
                        .param("username", "teammanager1"))
                .andExpect(status().is3xxRedirection());

        String updatedRole = userRepository.findAuthorityByUsername("teammanager1");
        assertEquals("ROLE_ADMIN", updatedRole);
    }
}