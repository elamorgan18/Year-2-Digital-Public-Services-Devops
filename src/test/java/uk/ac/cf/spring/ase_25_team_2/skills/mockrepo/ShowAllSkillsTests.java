package uk.ac.cf.spring.ase_25_team_2.skills.mockrepo;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import uk.ac.cf.spring.ase_25_team_2.skills.TransferableSkills;
import uk.ac.cf.spring.ase_25_team_2.skills.TransferableSkillsRepositoryImpl;
import uk.ac.cf.spring.ase_25_team_2.skills.TransferableSkillsService;



import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class ShowAllSkillsTests {

    @Autowired
    private TransferableSkillsService skillService;

    @MockitoBean
    private TransferableSkillsRepositoryImpl skillRepositoryImpl;

    @Test
    public void testViewSkills() {
        // mock 5 transferable skills
        List<TransferableSkills> mockSkills = new ArrayList<>();
        mockSkills.add(new TransferableSkills(1L, "Stakeholder engagement",
                "Ability to build trust and maintain productive relationships."));
        mockSkills.add(new TransferableSkills(2L, "Interpersonal skills",
                "Skilled at fostering collaboration and rapport in team environments."));
        mockSkills.add(new TransferableSkills(3L, "Problem solving",
                "Capacity to analyze issues and develop effective solutions."));
        mockSkills.add(new TransferableSkills(4L, "Adaptability",
                "Flexibility to adjust to new challenges and environments."));
        mockSkills.add(new TransferableSkills(5L, "Communication",
                "Clear and effective exchange of ideas."));

        // mock repository call
        Mockito.when(skillRepositoryImpl.findAll()).thenReturn(mockSkills);

        // service call
        List<TransferableSkills> allSkills = skillService.getAllSkills();

        // assertions
        assertEquals(5, allSkills.size());
        TransferableSkills skill1 = allSkills.get(0);
        assertEquals(1L, skill1.getId());
        assertEquals("Stakeholder engagement", skill1.getTitle());
        assertEquals("Ability to build trust and maintain productive relationships.", skill1.getDescription());

        // verify repository call
        Mockito.verify(skillRepositoryImpl).findAll();
    }
}