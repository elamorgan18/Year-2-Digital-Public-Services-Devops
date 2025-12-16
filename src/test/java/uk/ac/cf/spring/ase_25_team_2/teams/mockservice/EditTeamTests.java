package uk.ac.cf.spring.ase_25_team_2.teams.mockservice;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import uk.ac.cf.spring.ase_25_team_2.teams.Team;
import uk.ac.cf.spring.ase_25_team_2.teams.TeamServiceImpl;

import java.util.Arrays;
import java.util.List;

import static org.hamcrest.Matchers.containsString;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@WithMockUser(username = "admin", roles = "ADMIN")
public class EditTeamTests {

    @MockitoBean
    private TeamServiceImpl teamServiceImpl;

    @Autowired
    private MockMvc mvc;

    @Test
    public void shouldLoadEditForm_AndPopulateFields() throws Exception {

        Team existingTeam = new Team("Old Title", "Old Description");
        existingTeam.setId(10L);

        // when the controller asks for id 10, return this team
        Mockito.when(teamServiceImpl.getTeamById(10L)).thenReturn(existingTeam);


        mvc.perform(get("/teams/edit/10").secure(true))
                .andExpect(status().isOk())
                .andExpect(view().name("teams/team-management"))
                // check that we are in edit mode
                .andExpect(model().attribute("editMode", true))
                .andExpect(content().string(containsString("Old Title")))
                .andExpect(content().string(containsString("Old Description")));

        // verify service impl gets that team to edit
        verify(teamServiceImpl, times(1)).getTeamById(10L);
    }

    @Test
    public void shouldUpdateTeam_AndVerifyItChangesOnPage() throws Exception {

        // The data we are sending to update
        String updatedTitle = "Updated Alpha Team";
        String updatedDesc = "Updated Description";

        // perform the Update with new title and description
        mvc.perform(post("/teams/update").secure(true)
                        .param("id", "1")
                        .param("title", updatedTitle)
                        .param("description", updatedDesc)
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/teams"));

        // verify service was called
        verify(teamServiceImpl, times(1)).updateTeam(ArgumentMatchers.any(Team.class));

        // prepare the view for the redirect
        // since the service is mocked, we must manually tell it to return the updated version
        // when the controller asks for the list again.
        Team updatedTeamObj = new Team(updatedTitle, updatedDesc);
        updatedTeamObj.setId(1L);
        List<Team> teamsList = Arrays.asList(updatedTeamObj);

        Mockito.when(teamServiceImpl.getAllTeams()).thenReturn(teamsList);

        // check the page
        MvcResult result = mvc.perform(get("/teams").secure(true))
                .andExpect(status().isOk())
                .andReturn();

        String htmlContent = result.getResponse().getContentAsString();

        // check HTML
        assertTrue(htmlContent.contains(updatedTitle), "Page should contain the new updated title");
        assertTrue(htmlContent.contains(updatedDesc), "Page should contain the new updated description");
    }
}