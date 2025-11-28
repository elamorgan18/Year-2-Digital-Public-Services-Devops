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
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@WithMockUser(username = "admin", roles = "ADMIN")
public class EditTeamTests {

    @Autowired
    private TeamService teamService;

    @MockitoBean
    private TeamRepositoryImpl teamRepositoryImpl;

    @Test
    public void shouldUpdateTeam_AndVerifyRepositoryInteraction() {

        // create a team object representing the data coming from the edit form
        Team teamToUpdate = new Team("Original Title", "Original Description");
        teamToUpdate.setId(1L);

        // change the data to simulate an edit
        teamToUpdate.setTitle("Updated Title");
        teamToUpdate.setDescription("Updated Description");

        // call the service method
        teamService.updateTeam(teamToUpdate);

        // verify that the Repository's update method was called exactly once with this object
        verify(teamRepositoryImpl, times(1)).update(teamToUpdate);
    }

    @Test
    public void shouldUpdateTeam_AndMockRetrieval() {

        Team updatedTeam = new Team("New Name", "New Desc");
        updatedTeam.setId(5L);

        // update
        teamService.updateTeam(updatedTeam);

        // mock the repository to return the updated team
        Mockito.when(teamRepositoryImpl.findById(5L)).thenReturn(updatedTeam);

        // retrieve
        Team result = teamService.getTeamById(5L);

        assertEquals("New Name", result.getTitle());
        assertEquals("New Desc", result.getDescription());

        // verify both methods were called on the repo
        verify(teamRepositoryImpl, times(1)).update(updatedTeam);
        verify(teamRepositoryImpl, times(1)).findById(5L);
    }
}