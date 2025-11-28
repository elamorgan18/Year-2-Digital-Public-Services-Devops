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

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@WithMockUser(username = "admin", roles = "ADMIN")
public class DeleteTeamTests {

    @Autowired
    private TeamService teamService;

    @MockitoBean
    private TeamRepositoryImpl teamRepositoryImpl;

    @Test
    public void shouldDeleteTeam_AndVerifyRepositoryInteraction() {
        Team team1 = new Team("Alpha Team", "Description A");
        team1.setId(1L);

        Team team2 = new Team("Bravo Team", "Description B");
        team2.setId(2L);

        Team team3 = new Team("Charlie Team", "Description C");
        team3.setId(3L);

        teamService.deleteTeam(2L);

        verify(teamRepositoryImpl, times(1)).delete(2L);

        List<Team> remainingTeams = Arrays.asList(team1, team3);
        Mockito.when(teamRepositoryImpl.findAll()).thenReturn(remainingTeams);

        List<Team> currentTeams = teamService.getAllTeams();

        assertEquals(2, currentTeams.size());
        assertTrue(currentTeams.contains(team1));
        assertTrue(currentTeams.contains(team3));
        assertFalse(currentTeams.contains(team2));
    }
}