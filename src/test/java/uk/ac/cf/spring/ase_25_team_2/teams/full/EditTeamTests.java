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

import static org.junit.jupiter.api.Assertions.assertEquals;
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
public class EditTeamTests {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private TeamRepositoryImpl teamRepository;

    @Test
    public void shouldUpdateTeam_AndVerifyItChangesInDatabaseAndPage() throws Exception {

        //given a team exists in the database with old information
        Team originalTeam = new Team("Old Title", "Old Description");
        teamRepository.save(originalTeam);

        // retrieve from DB to get the auto-generated ID
        List<Team> allTeams = teamRepository.findAll();
        Team savedTeam = allTeams.get(0);
        Long teamId = savedTeam.getId();

        String newTitle = "New Updated Title";
        String newDescription = "New Updated Description";

        // when we perform a post update request with new information
        mvc.perform(post("/teams/update").secure(true)
                        .param("id", String.valueOf(teamId))
                        .param("title", newTitle)
                        .param("description", newDescription)
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/teams"));

        // then the UI should display the new title and not the old one
        MvcResult result = mvc.perform(get("/teams").secure(true))
                .andExpect(status().isOk())
                .andReturn();

        String htmlContent = result.getResponse().getContentAsString();

        // check for new data
        assertTrue(htmlContent.contains(newTitle), "HTML should contain the new title");
        assertTrue(htmlContent.contains(newDescription), "HTML should contain the new description");

        // then the Database should reflect the changes
        Team teamFromDb = teamRepository.findById(teamId);

        assertEquals(newTitle, teamFromDb.getTitle(), "Database should have the new title");
        assertEquals(newDescription, teamFromDb.getDescription(), "Database should have the new description");
    }
}