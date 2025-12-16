package uk.ac.cf.spring.ase_25_team_2.teams.full;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import uk.ac.cf.spring.ase_25_team_2.teams.Team;
import uk.ac.cf.spring.ase_25_team_2.teams.TeamRepositoryImpl;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@WithMockUser(username = "admin", roles = "ADMIN")
public class DeleteTeamTests {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private TeamRepositoryImpl teamRepository;

    @Test
    public void shouldDeleteTeam_AndVerifyItIsGoneFromDatabaseAndPage() throws Exception {
        // given i have created 3 teams and save to the database
        Team t1 = new Team("Team 1", "Description 1");
        Team t2 = new Team("Team 2", "Description 2");
        Team t3 = new Team("Team 3", "Description 3");

        teamRepository.save(t1);
        teamRepository.save(t2);
        teamRepository.save(t3);

        // retrieve from DB to get the auto-generated ID for Team 2
        List<Team> initialTeams = teamRepository.findAll();

        Team teamToDelete = initialTeams.stream()
                .filter(t -> t.getTitle().equals("Team 2"))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Team 2 not found in setup"));

        Long idToDelete = teamToDelete.getId();

        // when we perform a post delete team
        mvc.perform(post("/teams/delete/" + idToDelete).secure(true)
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/teams"));

        // them the team should not be on the UI
        MvcResult result = mvc.perform(get("/teams").secure(true))
                .andExpect(status().isOk())
                .andReturn();

        String htmlContent = result.getResponse().getContentAsString();

        // Team 1 and Team 3 should still be there
        assertTrue(htmlContent.contains("Team 1"), "HTML should contain Team 1");
        assertTrue(htmlContent.contains("Team 3"), "HTML should contain Team 3");

        // Team 2 should be gone
        assertFalse(htmlContent.contains("Team 2"), "The HTML should not contain the deleted Team 2");

        // Then there should be no Team 2 in the database
        List<Team> teamsAfterDelete = teamRepository.findAll();

        boolean isTeam2StillInDb = teamsAfterDelete.stream()
                .anyMatch(t -> t.getTitle().equals("Team 2"));

        assertFalse(isTeam2StillInDb, "Team 2 should strictly NOT be in the database");
    }
}