package uk.ac.cf.spring.ase_25_team_2.teams.full;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.transaction.annotation.Transactional;
import uk.ac.cf.spring.ase_25_team_2.teams.TeamRepository;


import static org.hamcrest.Matchers.containsString;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class ViewTeamSkillsAndFilterTests {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private JdbcTemplate jdbc;

    @Autowired
    private TeamRepository teamRepo;


    private static final String MANAGER_USERNAME = "manager1";
    private static final String TEAM_NAME = "Java Dev Team";
    private static final String EXPERT_NAME = "Java Expert";
    private static final String SKILL_NAME = "Java Programming";

    // Dynamic ids (fetched during setup to ensure reliability)
    private Long teamId;
    private Long expertUserId;

    /**
     * Setting up for the tests-
     * The methods to add the data below are not yet developed so I have to insert directly into the database here.
     * Once these are developed this test could be updated to use instead of directly inserting data here.
     * 1. A Manager exists.
     * 2. A Team exists.
     * 3. A "Java Expert" user exists (Not in team yet).
     * 4. The Expert has answered yes to 5 items linked to "Java Programming".
     */
    @BeforeEach
    public void setupDatabaseState() {
        // 1. Ensure Outcome exists (for FK)
        jdbc.update("INSERT INTO outcome (title, description) VALUES ('Outcome A', 'Desc')");
        Long outcomeId = jdbc.queryForObject("SELECT id FROM outcome LIMIT 1", Long.class);

        // 2. Create Manager
        jdbc.update("INSERT INTO users (username, password, full_name, email, telephone) VALUES (?, 'pass', 'Manager One', 'm@test.com', '123')", MANAGER_USERNAME);
        Long managerId = jdbc.queryForObject("SELECT id FROM users WHERE username = ?", Long.class, MANAGER_USERNAME);

        // 3. Create Team and Link to Manager
        jdbc.update("INSERT INTO teams (title, description) VALUES (?, 'Desc')", TEAM_NAME);
        teamId = jdbc.queryForObject("SELECT id FROM teams WHERE title = ?", Long.class, TEAM_NAME);
        jdbc.update("INSERT INTO team_managers (team_id, user_id) VALUES (?, ?)", teamId, managerId);

        // 4. Create Skill
        jdbc.update("INSERT INTO transferable_skills (title, description) VALUES (?, 'Desc')", SKILL_NAME);
        Long skillId = jdbc.queryForObject("SELECT id FROM transferable_skills WHERE title = ?", Long.class, SKILL_NAME);

        // 5. Create Expert User
        jdbc.update("INSERT INTO users (username, password, full_name, email, telephone) VALUES ('expert', 'pass', ?, 'e@test.com', '123')", EXPERT_NAME);
        expertUserId = jdbc.queryForObject("SELECT id FROM users WHERE full_name = ?", Long.class, EXPERT_NAME);

        // 6. Make User qualified (Create 5 items, Link to Skill, User answers YES)
        for (int i = 0; i < 5; i++) {
            String itemTitle = "Item " + i;
            jdbc.update("INSERT INTO assessment_item (title, capability, description, outcome_id) VALUES (?, 'Cap', 'Desc', ?)", itemTitle, outcomeId);
            Long itemId = jdbc.queryForObject("SELECT id FROM assessment_item WHERE title = ?", Long.class, itemTitle);

            // Link Item-Skill
            jdbc.update("INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (?, ?)", itemId, skillId);

            // User Answers YES
            jdbc.update("INSERT INTO user_assessment_status (user_id, assessment_item_id, status_level, is_complete, last_updated) VALUES (?, ?, 'YES', true, NOW())", expertUserId, itemId);
        }
    }

    @Test
    @WithMockUser(username = MANAGER_USERNAME, roles = "MANAGER")
    public void shouldFilterUsersAndShowExpertInDropdown() throws Exception {

        // filter by Java skill
        mvc.perform(get("/teams/manage-my-teams/{id}", teamId).secure(true)
                        .param("skillFilter", "Java"))
                .andDo(print())
                .andExpect(status().isOk())
                // the Expert user appears in the dropdown
                .andExpect(content().string(containsString(EXPERT_NAME)));
    }

    @Test
    @WithMockUser(username = MANAGER_USERNAME, roles = "MANAGER")
    public void shouldAddExpertAndMoveSkillToProfile() throws Exception {

        // given "Java Programming" is initially lacking

        // when we add the Expert to the team
        mvc.perform(post("/teams/manage-my-teams/{id}/add", teamId).secure(true)
                        .param("userId", String.valueOf(expertUserId))
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/teams/manage-my-teams/" + teamId));

        // view the page again
        MvcResult result = mvc.perform(get("/teams/manage-my-teams/{id}", teamId).secure(true))
                .andExpect(status().isOk())
                .andReturn();

        String content = result.getResponse().getContentAsString();

        //skill logic
        int skillIndex = content.indexOf(SKILL_NAME);
        int lackingHeaderIndex = content.indexOf("Skills Lacking");

        // then the skill must appear before the "Skills Lacking" header
        assertTrue(skillIndex < lackingHeaderIndex,
                "Skill '" + SKILL_NAME + "' should be in the Profile section (before Lacking)");

        // then the score should be 1
        assertTrue(content.contains(">1</span>"));
    }

    @Test
    @WithMockUser(username = MANAGER_USERNAME, roles = "MANAGER")
    public void shouldRemoveExpertAndMoveSkillToLacking() throws Exception {

        // adding the expert to the team
        teamRepo.addUserToTeam(teamId, expertUserId);

        // remove the user
        mvc.perform(post("/teams/manage-my-teams/{id}/remove", teamId).secure(true)
                        .param("userId", String.valueOf(expertUserId))
                        .with(csrf()))
                .andExpect(status().is3xxRedirection());

        // view the page
        MvcResult result = mvc.perform(get("/teams/manage-my-teams/{id}", teamId).secure(true))
                .andExpect(status().isOk())
                .andReturn();

        String content = result.getResponse().getContentAsString();

        int skillIndex = content.indexOf(SKILL_NAME);
        int lackingHeaderIndex = content.indexOf("Skills Lacking");

        // the skill must appear after the "Skills Lacking" header
        assertTrue(skillIndex > lackingHeaderIndex,
                "Skill '" + SKILL_NAME + "' should be in the Lacking section after removing user");
    }
}