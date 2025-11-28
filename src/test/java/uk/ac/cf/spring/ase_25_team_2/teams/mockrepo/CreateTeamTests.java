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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@WithMockUser(username = "admin", roles = "ADMIN")
public class CreateTeamTests {

    @Autowired
    private TeamService teamService;

    @MockitoBean
    private TeamRepositoryImpl teamRepositoryImpl;

    @Test
    public void testCreateTeam() {
        Team newTeam = new Team("Innovation Team", "Focuses on things");

        // call the service
        Team createdTeam = teamService.createTeam(newTeam);

        // check the object returned by the service
        assertNotNull(createdTeam);
        assertEquals("Innovation Team", createdTeam.getTitle());
        assertEquals("Focuses on things", createdTeam.getDescription());

        // ensure the Repository 'save' method was called
        verify(teamRepositoryImpl, times(1)).save(newTeam);
    }
}
