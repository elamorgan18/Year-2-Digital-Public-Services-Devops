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

@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@WithMockUser(username = "manager1", roles = "MANAGER")
public class RemoveUserFromTeamTests {

    @Autowired
    private TeamServiceImpl teamService;

    @MockitoBean
    private TeamRepositoryImpl teamRepositoryImpl;

    @Test
    public void testRemoveMemberDelegatesToRepository() {
        Long teamId = 1L;
        Long userIdToRemove = 20L;

        // call the service method
        teamService.removeMember(teamId, userIdToRemove);

        // verify that the Service correctly called the Repository
        Mockito.verify(teamRepositoryImpl).removeUserFromTeam(teamId, userIdToRemove);
    }

}