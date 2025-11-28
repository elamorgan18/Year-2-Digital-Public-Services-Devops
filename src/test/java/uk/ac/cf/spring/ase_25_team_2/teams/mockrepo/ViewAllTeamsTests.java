package uk.ac.cf.spring.ase_25_team_2.teams.mockrepo;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import uk.ac.cf.spring.ase_25_team_2.teams.Team;
import uk.ac.cf.spring.ase_25_team_2.teams.TeamRepositoryImpl;
import uk.ac.cf.spring.ase_25_team_2.teams.TeamService;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@WithMockUser(username = "admin", roles = "ADMIN")
public class ViewAllTeamsTests {

    @Autowired
    private TeamService teamService;

    @MockitoBean
    private TeamRepositoryImpl teamRepositoryImpl;

    @Test
    public void testViewAllTeams() {
        // mock 5 teams
        List<Team> mockTeams = new ArrayList<>();
        mockTeams.add(new Team("Team 1", "Team 1 description"));
        mockTeams.add(new Team("Team 2", "Team 2 description"));
        mockTeams.add(new Team("Team 3", "Team 3 description"));
        mockTeams.add(new Team("Team 4", "Team 4 description"));
        mockTeams.add(new Team("Team 5", "Team 5 description"));

        //mock repository call

        Mockito.when(teamRepositoryImpl.findAll()).thenReturn(mockTeams);

        List<Team> allTeams = teamService.getAllTeams();

        assertEquals(5, allTeams.size());
        Team team1 = allTeams.get(0);
//        assertEquals(1L, team1.getId());
        assertEquals("Team 1", team1.getTitle());
        assertEquals("Team 1 description", team1.getDescription());

        Mockito.verify(teamRepositoryImpl).findAll();
    }
}
