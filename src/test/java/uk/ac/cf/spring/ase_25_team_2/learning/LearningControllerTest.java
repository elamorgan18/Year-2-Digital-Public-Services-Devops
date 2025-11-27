package uk.ac.cf.spring.ase_25_team_2.learning;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import uk.ac.cf.spring.ase_25_team_2.outcome.Outcome;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class LearningControllerTest {

    @Autowired
    private MockMvc mvc;

    @MockitoBean
    private LearningService learningService;

    @Test
    @WithMockUser(authorities = "ROLE_USER")
    void loadsLearningPage() throws Exception {

        Outcome o1 = new Outcome();
        o1.setTitle("Building a Team");

        when(learningService.getAllOutcomes()).thenReturn(List.of(o1));

        mvc.perform(get("/learning"))
                .andExpect(status().isOk())
                .andExpect(view().name("learning/learning"))
                .andExpect(model().attributeExists("outcomes"));
    }
}
