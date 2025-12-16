package uk.ac.cf.spring.ase_25_team_2.teams.mockservice;

import org.junit.jupiter.api.Test;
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

import static org.junit.jupiter.api.Assertions.assertFalse;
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
public class DeleteTeamTests {

    @MockitoBean
    private TeamServiceImpl teamServiceImpl;

    @Autowired
    private MockMvc mvc;

    @Test
    public void shouldDeleteTeamSuccessfully() throws Exception {

        Long teamIdToDelete = 1L;

        mvc.perform(post("/teams/delete/{id}", teamIdToDelete).secure(true)
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/teams"));

        verify(teamServiceImpl, times(1)).deleteTeam(teamIdToDelete);
    }

    @Test
    public void shouldDeleteTeam_AndVerifyItDisappearsFromPage() throws Exception {
        Team team1 = new Team("Alpha Team", "Description A");
        team1.setId(1L);

        Team team2 = new Team("Bravo Team", "Description B");
        team2.setId(2L);

        Team team3 = new Team("Charlie Team", "Description C");
        team3.setId(3L);

        List<Team> remainingTeams = Arrays.asList(team1, team3);
        Mockito.when(teamServiceImpl.getAllTeams()).thenReturn(remainingTeams);

        mvc.perform(post("/teams/delete/2").secure(true)
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/teams"));

        MvcResult result = mvc.perform(get("/teams").secure(true))
                .andExpect(status().isOk())
                .andExpect(view().name("teams/team-management"))
                .andReturn();

        String htmlContent = result.getResponse().getContentAsString();

        verify(teamServiceImpl).deleteTeam(2L);

        assertTrue(htmlContent.contains("Alpha Team"), "Page should contain Alpha Team");
        assertTrue(htmlContent.contains("Charlie Team"), "Page should contain Charlie Team");

        assertFalse(htmlContent.contains("Bravo Team"), "Page should NOT contain the deleted Bravo Team");
    }
}