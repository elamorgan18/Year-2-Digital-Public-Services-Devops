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
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@WithMockUser(username = "admin", roles = "ADMIN")
public class ViewAllTeamsTests {


    @Autowired
    private MockMvc mvc;

    @Autowired
    private TeamRepositoryImpl teamRepository;

    @Test
    public void viewAllTeams() throws Exception {
        MvcResult result = mvc
                .perform(get("/teams").secure(true))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        String content = result.getResponse().getContentAsString();

        assertTrue(content.contains("Human Resources"));
        assertTrue(content.contains("Finance"));
        assertTrue(content.contains("IT Support"));

        // checking the database
        List<Team> allTeams = teamRepository.findAll();

        // ensure the list isn't empty
        assertFalse(allTeams.isEmpty(), "Database should not be empty");

        // check for specific teams in the list
        boolean hasHR = allTeams.stream()
                .anyMatch(team -> team.getTitle().equals("Human Resources"));

        boolean hasFinance = allTeams.stream()
                .anyMatch(team -> team.getTitle().equals("Finance"));

        boolean hasIT = allTeams.stream()
                .anyMatch(team -> team.getTitle().equals("IT Support"));

        assertTrue(hasHR, "Repository should contain 'Human Resources'");
        assertTrue(hasFinance, "Repository should contain 'Finance'");
        assertTrue(hasIT, "Repository should contain 'IT Support'");
    }

}
