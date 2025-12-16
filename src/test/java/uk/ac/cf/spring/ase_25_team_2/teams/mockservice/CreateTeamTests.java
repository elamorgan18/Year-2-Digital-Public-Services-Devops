package uk.ac.cf.spring.ase_25_team_2.teams.mockservice;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import uk.ac.cf.spring.ase_25_team_2.teams.Team;
import uk.ac.cf.spring.ase_25_team_2.teams.TeamServiceImpl;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@WithMockUser(username = "admin", roles = "ADMIN")
public class CreateTeamTests {

    @MockitoBean
    private TeamServiceImpl teamServiceImpl;

    @Autowired
    private MockMvc mvc;

    @Test
    public void shouldCreateTeamSuccessfully() throws Exception {
        // perform post request with valid data
        mvc.perform(post("/teams/create").secure(true)
                        .param("title", "New Alpha Team")
                        .param("description", "A valid description for the new team")
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/teams"));

        verify(teamServiceImpl, times(1)).createTeam(ArgumentMatchers.any(Team.class));
    }

    @Test
    public void shouldNotCreateTeamWhenValidationFails() throws Exception {
        // perform post request with invalid data
        mvc.perform(post("/teams/create").secure(true)
                        .param("title", "")
                        .param("description", "Description is valid but title is not")
                        .with(csrf()))
                .andExpect(status().isOk())
                .andExpect(view().name("teams/team-management"))
                .andExpect(model().attributeHasFieldErrors("team", "title"));

        // verify the Service was never called
        verify(teamServiceImpl, times(0)).createTeam(ArgumentMatchers.any(Team.class));
    }


    // Checking that all the validation error messages show up

    @Test
    public void shouldShowError_WhenTitleIsTooBig() throws Exception {
        String longTitle = "a".repeat(101); // 101 chars

        MvcResult result = mvc.perform(post("/teams/create").secure(true)
                        .param("title", longTitle)
                        .param("description", "Valid description for team")
                        .with(csrf()))
                .andExpect(status().isOk())
                .andReturn();

        String content = result.getResponse().getContentAsString();

        assertTrue(content.contains("Title must not exceed 100 characters"), "Should display long title error");
    }


    @Test
    public void shouldShowError_WhenDescriptionIsBlank() throws Exception {
        MvcResult result = mvc.perform(post("/teams/create").secure(true)
                        .param("title", "Valid Title")
                        .param("description", "") // Blank
                        .with(csrf()))
                .andExpect(status().isOk())
                .andReturn();

        String content = result.getResponse().getContentAsString();

        assertTrue(content.contains("Description is required"), "Should display blank description error");
    }

    @Test
    public void shouldShowError_WhenDescriptionIsTooSmall() throws Exception {
        MvcResult result = mvc.perform(post("/teams/create").secure(true)
                        .param("title", "Valid Title")
                        .param("description", "Short") // 5 chars
                        .with(csrf()))
                .andExpect(status().isOk())
                .andReturn();

        String content = result.getResponse().getContentAsString();

        assertTrue(content.contains("Description must be more than 10 characters"), "Should display short description error");
    }

    @Test
    public void shouldShowError_WhenDescriptionIsTooBig() throws Exception {
        String longDescription = "a".repeat(256); // 256 chars

        MvcResult result = mvc.perform(post("/teams/create").secure(true)
                        .param("title", "Valid Title")
                        .param("description", longDescription)
                        .with(csrf()))
                .andExpect(status().isOk())
                .andReturn();

        String content = result.getResponse().getContentAsString();

        assertTrue(content.contains("Description must not exceed 255 characters"), "Should display long description error");
    }
}
