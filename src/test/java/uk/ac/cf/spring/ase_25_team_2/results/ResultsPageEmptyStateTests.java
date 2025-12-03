package uk.ac.cf.spring.ase_25_team_2.results;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import uk.ac.cf.spring.ase_25_team_2.assessment_item.AssessmentItemService;
import uk.ac.cf.spring.ase_25_team_2.skills.TransferableSkillsService;
import uk.ac.cf.spring.ase_25_team_2.users.User;
import uk.ac.cf.spring.ase_25_team_2.users.UserService;

import java.util.Collections;

import static org.hamcrest.Matchers.empty;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ResultsPageController.class)
public class ResultsPageEmptyStateTests {

    @Autowired
    private MockMvc mockMvc;

    @MockBean private UserService userService;
    @MockBean private TransferableSkillsService transferableSkillsService;
    @MockBean private AssessmentItemService assessmentService;

    @Test
    @WithMockUser(username = "newuser", roles = "USER")
    @DisplayName("Should handle empty skills list gracefully (e.g. new user)")
    public void shouldHandleEmptySkills() throws Exception {
        // Mock User
        User mockUser = new User();
        mockUser.setId(99L);
        mockUser.setUsername("newuser");
        given(userService.findByUsername("newuser")).willReturn(mockUser);

        // Mock Empty Data
        given(transferableSkillsService.getScoredSkillsForUser(99L)).willReturn(Collections.emptyList());
        given(assessmentService.getLastActivityDate(99L)).willReturn("Never");
        given(assessmentService.getCompletionPercentage(99L)).willReturn(0);

        mockMvc.perform(get("/results"))
                .andExpect(status().isOk())
                .andExpect(view().name("results/results"))
                .andExpect(model().attribute("strengths", empty()))
                .andExpect(model().attribute("weaknesses", empty()))
                .andExpect(model().attribute("progress", 0))
                .andExpect(model().attribute("lastDate", "Never"));
    }
}
