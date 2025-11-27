package uk.ac.cf.spring.ase_25_team_2.learning;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import uk.ac.cf.spring.ase_25_team_2.outcome.Outcome;
import uk.ac.cf.spring.ase_25_team_2.outcome.OutcomeRepository;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class LearningServiceTest {

    @Mock
    private OutcomeRepository outcomeRepository;

    @InjectMocks
    private LearningService learningService;

    @Test
    void getAllOutcomes_returnsDataFromRepository() {
        Outcome o1 = new Outcome();
        o1.setTitle("Building a Team");

        Outcome o2 = new Outcome();
        o2.setTitle("Designing a user journey");

        when(outcomeRepository.findAll()).thenReturn(List.of(o1, o2));

        List<Outcome> result = learningService.getAllOutcomes();

        assertThat(result)
                .hasSize(2)
                .extracting(Outcome::getTitle)
                .containsExactly("Building a Team", "Designing a user journey");
    }
}
