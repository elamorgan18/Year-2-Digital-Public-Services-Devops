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

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@WithMockUser(username = "manager1", roles = "MANAGER")
public class ViewManagerTeamsTests {

    @MockitoBean
    private TeamServiceImpl teamServiceImpl;

    @Autowired
    private MockMvc mvc;

    @Test
    public void testViewManagerTeams() throws Exception {

        // Create a list of specific teams meant for this manager
        List<Team> mockTeams = new ArrayList<>();

        mockTeams.add(new Team("Finance Department", "Handling budgets and payroll"));
        mockTeams.add(new Team("Cyber Security", "Protecting internal systems"));

        // Mock the specific method called by the controller: getTeamsByManager
        Mockito.when(teamServiceImpl.getTeamsByManager("manager1")).thenReturn(mockTeams);

        MvcResult result = mvc
                .perform(get("/teams/manage-my-teams").secure(true))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        // Verify that the service was called with the correct username
        Mockito.verify(teamServiceImpl).getTeamsByManager("manager1");

        // Check the HTML content
        String content = result.getResponse().getContentAsString();

        // Check for Titles
        assertTrue(content.contains("Finance Department"));
        assertTrue(content.contains("Cyber Security"));

        // Check for Descriptions
        assertTrue(content.contains("Handling budgets and payroll"));
        assertTrue(content.contains("Protecting internal systems"));
    }
}