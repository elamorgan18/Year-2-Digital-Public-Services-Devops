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
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@WithMockUser(username = "admin", roles = "ADMIN")
public class CreateTeamTests {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private TeamRepositoryImpl teamRepository;

    @Test
    public void shouldCreateTeamAndDisplayIt() throws Exception {

        mvc.perform(post("/teams/create").secure(true)
                        .param("title", "Team 10")
                        .param("description", "Team 10 description")
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/teams"));


        MvcResult result = mvc.perform(get("/teams").secure(true))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        String content = result.getResponse().getContentAsString();

        assertTrue(content.contains("Team 10"), "The new team title should be visible");
        assertTrue(content.contains("Team 10 description"), "The new description should be visible");

        List<Team> allTeams = teamRepository.findAll();

        // Check if our new team is in that list
        boolean isSaved = allTeams.stream()
                .anyMatch(team -> team.getTitle().equals("Team 10"));

        assertTrue(isSaved, "The team should be found in the repository list");
    }

    @Test
    public void shouldNotCreateTeamNoTitle() throws Exception {

        MvcResult postResult = mvc.perform(post("/teams/create").secure(true)
                        .param("title", "") // Invalid Empty Title
                        .param("description", "Team 10 description")
                        .with(csrf()))
                .andExpect(status().isOk())
                .andReturn();

        String postContent = postResult.getResponse().getContentAsString();

        // check that the error message appeared on the form
        assertTrue(postContent.contains("Title is required"), "Validation error should appear");

        List<Team> allTeams = teamRepository.findAll();

        boolean isSaved = allTeams.stream()
                .anyMatch(team -> team.getDescription().equals("Team 10 description"));

        assertFalse(isSaved, "The invalid team should NOT be found in the repository list");

    }
}