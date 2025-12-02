package uk.ac.cf.spring.ase_25_team_2.teams.mockrepo;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import uk.ac.cf.spring.ase_25_team_2.teams.TeamRepositoryImpl;
import uk.ac.cf.spring.ase_25_team_2.teams.TeamServiceImpl;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;

@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@WithMockUser(username = "manager1", roles = "MANAGER")
public class AddUserToTeamTests {

    @Autowired
    private TeamServiceImpl teamService;

    @MockitoBean
    private TeamRepositoryImpl teamRepositoryImpl;

    @Test
    public void testAddMemberDelegatesToRepository() {
        Long teamId = 1L;
        Long userIdToAdd = 55L;

        teamService.addMember(teamId, userIdToAdd);

        // verify that the Service correctly called the Repository
        Mockito.verify(teamRepositoryImpl).addUserToTeam(teamId, userIdToAdd);
    }

    @Test
    public void testAddMemberThrowsExceptionWhenUserIsNull() {
        Long teamId = 1L;
        Long nullUserId = null;

        // call the service with a null user
        assertThrows(IllegalArgumentException.class, () -> {
            teamService.addMember(teamId, nullUserId);
        });

        // verify that the Repository was never called
        Mockito.verify(teamRepositoryImpl, Mockito.never()).addUserToTeam(anyLong(), any());
    }
}