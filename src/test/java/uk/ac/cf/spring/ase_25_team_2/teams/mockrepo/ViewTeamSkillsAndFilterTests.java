package uk.ac.cf.spring.ase_25_team_2.teams.mockrepo;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import uk.ac.cf.spring.ase_25_team_2.skills.ScoredSkillDTO;
import uk.ac.cf.spring.ase_25_team_2.skills.SkillScoreProjection;
import uk.ac.cf.spring.ase_25_team_2.skills.TransferableSkillsRepository;
import uk.ac.cf.spring.ase_25_team_2.skills.TransferableSkillsServiceImpl;
import uk.ac.cf.spring.ase_25_team_2.teams.TeamRepositoryImpl;
import uk.ac.cf.spring.ase_25_team_2.teams.TeamServiceImpl;
import uk.ac.cf.spring.ase_25_team_2.users.User;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@WithMockUser(username = "manager1", roles = "MANAGER")
public class ViewTeamSkillsAndFilterTests {

    // Service(s) under test
    @Autowired
    private TeamServiceImpl teamService;

    @Autowired
    private TransferableSkillsServiceImpl skillsService;

    // Repositories to Mock
    @MockitoBean
    private TeamRepositoryImpl teamRepositoryImpl;

    @MockitoBean
    private TransferableSkillsRepository transferableSkillsRepository;

    @MockitoBean
    private JdbcTemplate jdbcTemplate;


    static class MockProjection implements SkillScoreProjection {
        private final Long id;
        private final String title;
        private final String description;
        private final Integer score;

        public MockProjection(Long id, String title, String description, Integer score) {
            this.id = id;
            this.title = title;
            this.description = description;
            this.score = score;
        }
        @Override public Long getId() { return id; }
        @Override public String getTitle() { return title; }
        @Override public String getDescription() { return description; }
        @Override public Integer getScore() { return score; }
    }


    private User createUser(Long id, String name) {
        User user = new User();
        user.setId(id);
        user.setFullName(name);
        user.setEmail(name.toLowerCase().replace(" ", "") + "@test.com");
        return user;
    }

    @Test
    public void shouldGetAvailableUsersBySkill_Filtering() {
        Long teamId = 1L;
        String filterSkill = "Java";

        List<User> javaExperts = new ArrayList<>();
        javaExperts.add(createUser(99L, "Java Expert"));

        // mock the Repository behavior
        Mockito.when(teamRepositoryImpl.findUsersNotOnTeamWithSkill(teamId, filterSkill))
                .thenReturn(javaExperts);

        // call the Service
        List<User> result = teamService.getAvailableUsersBySkill(teamId, filterSkill);

        assertEquals(1, result.size(), "Should return exactly 1 user");
        assertEquals("Java Expert", result.get(0).getFullName());


        Mockito.verify(teamRepositoryImpl).findUsersNotOnTeamWithSkill(teamId, filterSkill);
    }

    @Test
    public void shouldGetTeamSkillProfile_ReturnsCorrectDTOs() {
        Long teamId = 1L;

        List<SkillScoreProjection> dbResponse = new ArrayList<>();
        dbResponse.add(new MockProjection(1L, "Communication", "Desc", 2));
        dbResponse.add(new MockProjection(2L, "Cyber Security", "Desc", 0));

        Mockito.when(transferableSkillsRepository.findTeamSkillProfile(teamId))
                .thenReturn(dbResponse);

        List<ScoredSkillDTO> result = skillsService.getTeamSkillProfile(teamId);

        assertEquals(2, result.size());

        // check communication with score of 2
        ScoredSkillDTO comms = result.stream().filter(s -> s.getTitle().equals("Communication")).findFirst().get();
        assertEquals(2, comms.getScore());

        // check cyber security with score of 0
        ScoredSkillDTO cyber = result.stream().filter(s -> s.getTitle().equals("Cyber Security")).findFirst().get();
        assertEquals(0, cyber.getScore());
    }

    @Test
    public void shouldAddMember_UpdatesSkillProfile_Simulated() {
        Long teamId = 1L;
        Long newUserId = 99L;

        teamService.addMember(teamId, newUserId);

        Mockito.verify(teamRepositoryImpl).addUserToTeam(teamId, newUserId);

        List<SkillScoreProjection> updatedResponse = new ArrayList<>();
        // cyber security score increases from 0 to 1 because of the new user
        updatedResponse.add(new MockProjection(2L, "Cyber Security", "Desc", 1));

        Mockito.when(transferableSkillsRepository.findTeamSkillProfile(teamId))
                .thenReturn(updatedResponse);

        List<ScoredSkillDTO> result = skillsService.getTeamSkillProfile(teamId);

        // assert the score is now 1
        ScoredSkillDTO cyber = result.get(0);
        assertEquals("Cyber Security", cyber.getTitle());
        assertEquals(1, cyber.getScore(), "Score should be 1 after adding the expert user");
    }

    @Test
    public void shouldRemoveMember_UpdatesSkillProfile_Simulated() {
        Long teamId = 1L;
        Long userToRemoveId = 10L;

        teamService.removeMember(teamId, userToRemoveId);

        Mockito.verify(teamRepositoryImpl).removeUserFromTeam(teamId, userToRemoveId);

        // simulate that Communication score dropped from 1 to 0
        List<SkillScoreProjection> updatedResponse = new ArrayList<>();
        updatedResponse.add(new MockProjection(1L, "Communication", "Desc", 0));

        Mockito.when(transferableSkillsRepository.findTeamSkillProfile(teamId))
                .thenReturn(updatedResponse);

        List<ScoredSkillDTO> result = skillsService.getTeamSkillProfile(teamId);

        // assert score dropped
        assertEquals(0, result.get(0).getScore(), "Score should drop to 0 after removing the user");
    }

    @Test
    public void shouldRemoveMember_SkillRemainsIfScoreIsStillPositive() {
        Long teamId = 1L;
        Long userToRemoveId = 10L;

        teamService.removeMember(teamId, userToRemoveId);
        Mockito.verify(teamRepositoryImpl).removeUserFromTeam(teamId, userToRemoveId);


        // simulate that communication score dropped from 2 to 1 (Someone else still has it)
        List<SkillScoreProjection> updatedResponse = new ArrayList<>();
        updatedResponse.add(new MockProjection(1L, "Communication", "Desc", 1));

        Mockito.when(transferableSkillsRepository.findTeamSkillProfile(teamId))
                .thenReturn(updatedResponse);

        List<ScoredSkillDTO> result = skillsService.getTeamSkillProfile(teamId);

        // assert score is 1
        assertEquals(1, result.get(0).getScore(), "Score should still be positive (1)");
    }
}