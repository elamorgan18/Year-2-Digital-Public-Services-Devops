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
import uk.ac.cf.spring.ase_25_team_2.skills.ScoredSkillDTO;
import uk.ac.cf.spring.ase_25_team_2.skills.TransferableSkillsService;
import uk.ac.cf.spring.ase_25_team_2.teams.Team;
import uk.ac.cf.spring.ase_25_team_2.teams.TeamServiceImpl;
import uk.ac.cf.spring.ase_25_team_2.users.User;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@WithMockUser(username = "manager1", roles = "MANAGER")
public class ViewTeamSkillsAndFilterTests {

    @Autowired
    private MockMvc mvc;

    @MockitoBean
    private TeamServiceImpl teamService;

    @MockitoBean
    private TransferableSkillsService skillsService;

    // Helper methods to create dummy data

    private Team createMockTeam(Long id) {
        Team team = new Team("Human Resources", "HR Team Description");
        team.setId(id);
        return team;
    }

    private User createMockUser(Long id, String name) {
        User user = new User();
        user.setId(id);
        user.setFullName(name);
        user.setEmail(name.toLowerCase().replace(" ", "") + "@example.com");
        return user;
    }

    private ScoredSkillDTO createSkill(String title, int score) {
        return new ScoredSkillDTO(1L, title, "Description for " + title, score);
    }


    @Test
    public void shouldViewTeamMembers_LoadsPageWithSkills() throws Exception {
        Long teamId = 1L;

        // mock Team and access to page using manager
        Mockito.when(teamService.isManager(teamId, "manager1")).thenReturn(true);
        Mockito.when(teamService.getTeamById(teamId)).thenReturn(createMockTeam(teamId));

        // mock members of the team
        List<User> members = new ArrayList<>();
        members.add(createMockUser(10L, "Alice Member"));
        Mockito.when(teamService.getTeamMembers(teamId)).thenReturn(members);

        // mock the skills profile of the team
        List<ScoredSkillDTO> skillProfile = new ArrayList<>();
        skillProfile.add(createSkill("Communication", 2)); // has this skill
        skillProfile.add(createSkill("Cyber Security", 0)); // lacks this skill

        Mockito.when(skillsService.getTeamSkillProfile(teamId)).thenReturn(skillProfile);

        // mock available users
        Mockito.when(teamService.getAvailableUsers(teamId)).thenReturn(new ArrayList<>());


        // get request
        MvcResult result = mvc.perform(get("/teams/manage-my-teams/{id}", teamId).secure(true))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(view().name("teams/manage-team-members"))
                .andExpect(model().attributeExists("team", "currentMembers", "teamSkills", "availableUsers"))
                .andReturn();

        String content = result.getResponse().getContentAsString();

        // check Team Title
        assertTrue(content.contains("Human Resources"));

        // check "Communication" is visible (It has score 2)
        assertTrue(content.contains("Communication"), "The skill 'Communication' should appear on the page");

        // check "Cyber Security" is visible (It has score 0)
        assertTrue(content.contains("Cyber Security"), "The lacking skill 'Cyber Security' should appear on the page");

        // verify "Skills Lacking" section header exists
        assertTrue(content.contains("Skills Lacking"));

        // verify Cyber Security is specifically in the 'Skills Lacking' section
        assertTrue(content.indexOf("Cyber Security") > content.indexOf("Skills Lacking"),
                "Cyber Security should appear specifically in the Skills Lacking section");

        // verify the score "2" is shown for Communication
        assertTrue(content.contains(">2</span>"), "The score 2 should be displayed in the HTML span");
    }



    @Test
    public void shouldViewTeamMembers_WithSkillFilter() throws Exception {
        Long teamId = 1L;
        String filterSkill = "Java";


        Mockito.when(teamService.isManager(teamId, "manager1")).thenReturn(true);
        Mockito.when(teamService.getTeamById(teamId)).thenReturn(createMockTeam(teamId));
        Mockito.when(teamService.getTeamMembers(teamId)).thenReturn(new ArrayList<>());
        Mockito.when(skillsService.getTeamSkillProfile(teamId)).thenReturn(new ArrayList<>());

        // mock the user that we will filter and find
        List<User> javaExperts = new ArrayList<>();
        javaExperts.add(createMockUser(99L, "Java Expert"));

        Mockito.when(teamService.getAvailableUsersBySkill(teamId, filterSkill))
                .thenReturn(javaExperts);

        // perform the request
        MvcResult result = mvc.perform(get("/teams/manage-my-teams/{id}", teamId).secure(true)
                        .param("skillFilter", filterSkill))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(model().attribute("currentFilter", filterSkill))
                .andReturn();

        String content = result.getResponse().getContentAsString();

        // filtered user appears in the dropdown
        assertTrue(content.contains("Java Expert"));

        Mockito.verify(teamService).getAvailableUsersBySkill(teamId, filterSkill);

        // verify that the standard filter method was not called
        Mockito.verify(teamService, Mockito.never()).getAvailableUsers(teamId);
    }

    @Test
    public void shouldUpdateTeamSkills_WhenUserWithATeamLackingSkillIsAdded() throws Exception {
        Long teamId = 1L;
        Long newUserId = 99L;

        Mockito.when(teamService.isManager(teamId, "manager1")).thenReturn(true);

        // add the user
        mvc.perform(org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post("/teams/manage-my-teams/{id}/add", teamId).secure(true)
                        .param("userId", String.valueOf(newUserId))
                        .with(org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/teams/manage-my-teams/" + teamId));

        // verify service addMember was called
        Mockito.verify(teamService).addMember(teamId, newUserId);

        // "Cyber Security" was 0. Now, because we added the user, it is 1.
        List<ScoredSkillDTO> updatedSkillProfile = new ArrayList<>();
        updatedSkillProfile.add(createSkill("Cyber Security", 1));

        // return new data
        Mockito.when(teamService.getTeamById(teamId)).thenReturn(createMockTeam(teamId));
        Mockito.when(teamService.getTeamMembers(teamId)).thenReturn(new ArrayList<>());
        Mockito.when(skillsService.getTeamSkillProfile(teamId)).thenReturn(updatedSkillProfile);
        Mockito.when(teamService.getAvailableUsers(teamId)).thenReturn(new ArrayList<>());

        // see the updated page
        MvcResult result = mvc.perform(get("/teams/manage-my-teams/{id}", teamId).secure(true))
                .andExpect(status().isOk())
                .andReturn();

        String content = result.getResponse().getContentAsString();

        assertTrue(content.contains("Cyber Security"));

        // It should not be in the "Skills Lacking" section anymore.
        // It should be in the "Team Skill Profile" section (which comes before "Skills Lacking").
        int skillIndex = content.indexOf("Cyber Security");
        int lackingHeaderIndex = content.indexOf("Skills Lacking");

        assertTrue(skillIndex < lackingHeaderIndex,
                "After adding the expert user, 'Cyber Security' should move up to the Profile section (before Skills Lacking)");

        assertTrue(content.contains(">1</span>"));
    }

    @Test
    public void shouldUpdateSkills_WhenUserIsRemoved() throws Exception {
        Long teamId = 1L;
        Long userToRemoveId = 10L;

        Mockito.when(teamService.isManager(teamId, "manager1")).thenReturn(true);

        // remove the user
        mvc.perform(org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post("/teams/manage-my-teams/{id}/remove", teamId).secure(true)
                        .param("userId", String.valueOf(userToRemoveId))
                        .with(org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/teams/manage-my-teams/" + teamId));

        Mockito.verify(teamService).removeMember(teamId, userToRemoveId);


        // we removed the only person who knew "Communication". Score drops from 1 to 0.
        List<ScoredSkillDTO> updatedSkillProfile = new ArrayList<>();
        updatedSkillProfile.add(createSkill("Communication", 0));

        Mockito.when(teamService.getTeamById(teamId)).thenReturn(createMockTeam(teamId));
        Mockito.when(teamService.getTeamMembers(teamId)).thenReturn(new ArrayList<>());
        Mockito.when(skillsService.getTeamSkillProfile(teamId)).thenReturn(updatedSkillProfile);
        Mockito.when(teamService.getAvailableUsers(teamId)).thenReturn(new ArrayList<>());

        // get the page
        MvcResult result = mvc.perform(get("/teams/manage-my-teams/{id}", teamId).secure(true))
                .andExpect(status().isOk())
                .andReturn();

        String content = result.getResponse().getContentAsString();

        // "Communication" should now appear after the "Skills Lacking" header
        int skillIndex = content.indexOf("Communication");
        int lackingHeaderIndex = content.indexOf("Skills Lacking");

        assertTrue(skillIndex > lackingHeaderIndex,
                "After removing the user, 'Communication' should move down to the Skills Lacking section");
    }

    @Test
    public void shouldRetainSkillInProfile_WhenUserIsRemovedButSkillRemains() throws Exception {
        Long teamId = 1L;
        Long userToRemoveId = 10L;

        Mockito.when(teamService.isManager(teamId, "manager1")).thenReturn(true);

        // remove the user
        mvc.perform(org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post("/teams/manage-my-teams/{id}/remove", teamId).secure(true)
                        .param("userId", String.valueOf(userToRemoveId))
                        .with(org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/teams/manage-my-teams/" + teamId));

        Mockito.verify(teamService).removeMember(teamId, userToRemoveId);

        //2 people had "Communication", we are removing one of those users
        List<ScoredSkillDTO> updatedSkillProfile = new ArrayList<>();
        updatedSkillProfile.add(createSkill("Communication", 1)); // Score is now 1- team still qualifies to have this skill

        Mockito.when(teamService.getTeamById(teamId)).thenReturn(createMockTeam(teamId));
        Mockito.when(teamService.getTeamMembers(teamId)).thenReturn(new ArrayList<>());
        Mockito.when(skillsService.getTeamSkillProfile(teamId)).thenReturn(updatedSkillProfile);
        Mockito.when(teamService.getAvailableUsers(teamId)).thenReturn(new ArrayList<>());

        // get the page
        MvcResult result = mvc.perform(get("/teams/manage-my-teams/{id}", teamId).secure(true))
                .andExpect(status().isOk())
                .andReturn();

        String content = result.getResponse().getContentAsString();

        // check "Communication" is present
        assertTrue(content.contains("Communication"));

        // the score should be 1 (proving it decreased, but didn't disappear)
        assertTrue(content.contains(">1</span>"), "The score should update to display 1");

        // It should still be before the "Skills Lacking" header because the team still has the skill.
        int skillIndex = content.indexOf("Communication");
        int lackingHeaderIndex = content.indexOf("Skills Lacking");

        assertTrue(skillIndex < lackingHeaderIndex,
                "Even after removing a user, if the score is > 0, the skill should remain in the Profile section (before Skills Lacking)");
    }

    @Test
    public void shouldDisableDropdown_WhenFilterReturnsNoResults() throws Exception {
        Long teamId = 1L;
        String rareSkill = "Rocket Science";

        Mockito.when(teamService.isManager(teamId, "manager1")).thenReturn(true);
        Mockito.when(teamService.getTeamById(teamId)).thenReturn(createMockTeam(teamId));
        Mockito.when(teamService.getTeamMembers(teamId)).thenReturn(new ArrayList<>());
        Mockito.when(skillsService.getTeamSkillProfile(teamId)).thenReturn(new ArrayList<>());

        Mockito.when(teamService.getAvailableUsersBySkill(teamId, rareSkill))
                .thenReturn(new ArrayList<>());

        MvcResult result = mvc.perform(get("/teams/manage-my-teams/{id}", teamId).secure(true)
                        .param("skillFilter", rareSkill))
                .andExpect(status().isOk())
                .andReturn();

        String content = result.getResponse().getContentAsString();

        assertTrue(content.contains("No users found with this skill"),
                "Dropdown should show a 'No users found' message");

        // verify the 'Add to Team' button is disabled
        assertTrue(content.contains("disabled"),
                "The Add button should be disabled when no users are found");

        // verify the clear button is still there (so they can reset)
        assertTrue(content.contains("Clear"),
                "The Clear button should still be visible even if no results were found");
    }

    @Test
    public void shouldLoadStandardList_WhenFilterIsEmptyString() throws Exception {
        Long teamId = 1L;
        String emptyFilter = "";

        Mockito.when(teamService.isManager(teamId, "manager1")).thenReturn(true);
        Mockito.when(teamService.getTeamById(teamId)).thenReturn(createMockTeam(teamId));
        Mockito.when(teamService.getTeamMembers(teamId)).thenReturn(new ArrayList<>());
        Mockito.when(skillsService.getTeamSkillProfile(teamId)).thenReturn(new ArrayList<>());

        // mock the standard getAvailableUsers to return a result
        List<User> allUsers = new ArrayList<>();
        allUsers.add(createMockUser(50L, "Standard User"));
        Mockito.when(teamService.getAvailableUsers(teamId)).thenReturn(allUsers);

        MvcResult result = mvc.perform(get("/teams/manage-my-teams/{id}", teamId).secure(true)
                        .param("skillFilter", emptyFilter))
                .andExpect(status().isOk())
                .andReturn();

        String content = result.getResponse().getContentAsString();

        // verify it loaded the Standard User
        assertTrue(content.contains("Standard User"));

        //verify it called the standard service method, not the filter method
        Mockito.verify(teamService).getAvailableUsers(teamId);
        Mockito.verify(teamService, Mockito.never()).getAvailableUsersBySkill(Mockito.anyLong(), Mockito.anyString());

        // verify "Clear" button is not shown (because we aren't technically filtering)
        assertFalse(content.contains(">Clear</a>"), "Should NOT show the Clear button for empty input");
    }
}