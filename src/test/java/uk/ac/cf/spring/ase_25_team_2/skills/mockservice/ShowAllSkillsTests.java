package uk.ac.cf.spring.ase_25_team_2.skills.mockservice;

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
import uk.ac.cf.spring.ase_25_team_2.skills.TransferableSkills;
import uk.ac.cf.spring.ase_25_team_2.skills.TransferableSkillsServiceImpl;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@WithMockUser(username = "testUser", roles = "USER")
public class ShowAllSkillsTests {

    @MockitoBean
    private TransferableSkillsServiceImpl skillServiceImpl;

    @Autowired
    private MockMvc mvc;

    @Test
    public void testViewSkillsMockingService() throws Exception {

        // mock skills
        List<TransferableSkills> mockSkills = new ArrayList<>();
        mockSkills.add(new TransferableSkills(1L, "Stakeholder engagement",
                "Ability to build trust and maintain productive relationships."));
        mockSkills.add(new TransferableSkills(2L, "Interpersonal skills",
                "Skilled at fostering collaboration and rapport in team environments."));
        mockSkills.add(new TransferableSkills(3L, "Problem solving",
                "Capacity to analyze issues and develop effective solutions."));


        Mockito.when(skillServiceImpl.getAllSkills()).thenReturn(mockSkills);

        MvcResult result = mvc
                .perform(get("/transferable-skills").secure(true))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        Mockito.verify(skillServiceImpl).getAllSkills();

        String content = result.getResponse().getContentAsString();

        // checking that all 3 skills are present by checking their titles and descriptions
        assertTrue(content.contains("Stakeholder engagement"));
        assertTrue(content.contains("Ability to build trust"));
        assertTrue(content.contains("Interpersonal skills"));
        assertTrue(content.contains("Skilled at fostering collaboration"));
        assertTrue(content.contains("Problem solving"));
        assertTrue(content.contains("develop effective solutions"));
    }
}