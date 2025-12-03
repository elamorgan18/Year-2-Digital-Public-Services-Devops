package uk.ac.cf.spring.ase_25_team_2.results;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import uk.ac.cf.spring.ase_25_team_2.assessment_item.AssessmentItemService;
import uk.ac.cf.spring.ase_25_team_2.skills.ScoredSkillDTO;
import uk.ac.cf.spring.ase_25_team_2.skills.TransferableSkillsService;
import uk.ac.cf.spring.ase_25_team_2.users.User;
import uk.ac.cf.spring.ase_25_team_2.users.UserService;

import java.util.Arrays;
import java.util.List;

import static org.hamcrest.Matchers.*;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ResultsPageController.class)
public class ResultsPageScoringLogicTests {

    @Autowired
    private MockMvc mockMvc;

    @MockBean private UserService userService;
    @MockBean private TransferableSkillsService transferableSkillsService;
    @MockBean private AssessmentItemService assessmentService;

    @Test
    @WithMockUser(username = "testuser", roles = "USER")
    @DisplayName("Should correctly split skills into Strengths (>=5) and Weaknesses (<5)")
    public void shouldShowResults_WhenAuthenticated() throws Exception {
        // 1. Mock the User
        User mockUser = new User();
        mockUser.setId(1L);
        mockUser.setUsername("testuser");
        given(userService.findByUsername("testuser")).willReturn(mockUser);

        // 2. Mock Skills with different scores to test the threshold (Threshold is 5)
        ScoredSkillDTO strongSkill1 = new ScoredSkillDTO(1L, "Communication", "Desc", 10); // > 5
        ScoredSkillDTO strongSkill2 = new ScoredSkillDTO(2L, "Leadership", "Desc", 5);     // = 5 (Boundary)
        ScoredSkillDTO weakSkill1 = new ScoredSkillDTO(3L, "Finance", "Desc", 4);          // < 5 (Boundary)
        ScoredSkillDTO weakSkill2 = new ScoredSkillDTO(4L, "Coding", "Desc", 0);           // 0

        List<ScoredSkillDTO> mockSkills = Arrays.asList(strongSkill1, strongSkill2, weakSkill1, weakSkill2);
        given(transferableSkillsService.getScoredSkillsForUser(1L)).willReturn(mockSkills);

        // 3. Mock Stats
        given(assessmentService.getLastActivityDate(1L)).willReturn("03 December 2025");
        given(assessmentService.getCompletionPercentage(1L)).willReturn(85);

        // 4. Perform Request & Assertions
        mockMvc.perform(get("/results"))
                .andExpect(status().isOk())
                .andExpect(view().name("results/results"))

                // Assert Stats
                .andExpect(model().attribute("lastDate", "03 December 2025"))
                .andExpect(model().attribute("progress", 85))

                // Assert STRENGTHS (>= 5)
                .andExpect(model().attribute("strengths", hasSize(2)))
                .andExpect(model().attribute("strengths", hasItem(hasProperty("title", is("Communication")))))
                .andExpect(model().attribute("strengths", hasItem(hasProperty("title", is("Leadership")))))

                // Assert WEAKNESSES (< 5)
                .andExpect(model().attribute("weaknesses", hasSize(2)))
                .andExpect(model().attribute("weaknesses", hasItem(hasProperty("title", is("Finance")))))
                .andExpect(model().attribute("weaknesses", hasItem(hasProperty("title", is("Coding")))));
    }
}
