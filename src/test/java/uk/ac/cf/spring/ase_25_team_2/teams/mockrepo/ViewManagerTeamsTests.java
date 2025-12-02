package uk.ac.cf.spring.ase_25_team_2.teams.mockrepo;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import uk.ac.cf.spring.ase_25_team_2.teams.Team;
import uk.ac.cf.spring.ase_25_team_2.teams.TeamRepositoryImpl;
import uk.ac.cf.spring.ase_25_team_2.teams.TeamServiceImpl;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@WithMockUser(username = "manager1", roles = "MANAGER")
public class ViewManagerTeamsTests {

    @Autowired
    private TeamServiceImpl teamService;

    @MockitoBean
    private TeamRepositoryImpl teamRepositoryImpl;

    @Test
    public void testGetTeamsByManager() {
        List<Team> mockTeams = new ArrayList<>();
        mockTeams.add(new Team("Finance", "Finance Description"));
        mockTeams.add(new Team("HR", "HR Description"));
        mockTeams.add(new Team("IT Support", "IT Description"));

        String managerUsername = "manager1";

        // Telling the repository what to return when asked for this manager's teams
        Mockito.when(teamRepositoryImpl.findTeamsByManager(managerUsername)).thenReturn(mockTeams);

        // Call the service method
        List<Team> resultTeams = teamService.getTeamsByManager(managerUsername);

        // Verify the service returned exactly what the repo gave it
        assertEquals(3, resultTeams.size());

        Team firstTeam = resultTeams.get(0);
        assertEquals("Finance", firstTeam.getTitle());
        assertEquals("Finance Description", firstTeam.getDescription());

        Team lastTeam = resultTeams.get(2);
        assertEquals("IT Support", lastTeam.getTitle());

        // Ensure the service actually called the correct repository method
        Mockito.verify(teamRepositoryImpl).findTeamsByManager(managerUsername);
    }
}