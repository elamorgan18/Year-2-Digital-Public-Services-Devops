package uk.ac.cf.spring.ase_25_team_2.learning;

import org.springframework.stereotype.Service;
import uk.ac.cf.spring.ase_25_team_2.outcome.Outcome;
import uk.ac.cf.spring.ase_25_team_2.outcome.OutcomeRepository;

import java.util.List;

@Service
public class LearningService {

    private final OutcomeRepository outcomeRepository;

    public LearningService(OutcomeRepository outcomeRepository) {
        this.outcomeRepository = outcomeRepository;
    }

    /**
     * Returns all learning outcomes to show on the My learning page.
     */
    public List<Outcome> getAllOutcomes() {
        return outcomeRepository.findAll();
    }
}

