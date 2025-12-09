package uk.ac.cf.spring.ase_25_team_2.learning;

import org.springframework.stereotype.Service;
import uk.ac.cf.spring.ase_25_team_2.assessment_item.*;
import uk.ac.cf.spring.ase_25_team_2.outcome.Outcome;
import uk.ac.cf.spring.ase_25_team_2.outcome.OutcomeRepository;
import uk.ac.cf.spring.ase_25_team_2.results.OutcomeScoreDTO;
import uk.ac.cf.spring.ase_25_team_2.users.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class LearningOutcomeScoringService {

    private final OutcomeRepository outcomeRepository;
    private final AssessmentItemRepository assessmentItemRepository;
    private final UserAssessmentStatusRepository statusRepository;

    public LearningOutcomeScoringService(
            OutcomeRepository outcomeRepository,
            AssessmentItemRepository assessmentItemRepository,
            UserAssessmentStatusRepository statusRepository
    ) {
        this.outcomeRepository = outcomeRepository;
        this.assessmentItemRepository = assessmentItemRepository;
        this.statusRepository = statusRepository;
    }

    public List<OutcomeScoreDTO> getScoresForUser(User user) {

        List<Outcome> outcomes = outcomeRepository.findAll();
        List<OutcomeScoreDTO> scores = new ArrayList<>();

        for (Outcome outcome : outcomes) {
            List<AssessmentItem> questions =
                    assessmentItemRepository.findByOutcomeIdOrderByIdAsc(outcome.getId());

            int total = questions.size();
            int yesCount = 0;
            int answered = 0;

            for (AssessmentItem q : questions) {
                UserAssessmentStatusId id = new UserAssessmentStatusId();
                id.setUser(user.getId());
                id.setAssessmentItem(q.getId());

                Optional<UserAssessmentStatus> status = statusRepository.findById(id);

                if (status.isPresent() && status.get().isComplete()) {
                    answered++;
                    if ("Yes".equalsIgnoreCase(status.get().getStatusLevel())) {
                        yesCount++;
                    }
                }
            }

            boolean completed = (total > 0 && answered == total);

            int score = 0;
            String message = "Not Completed";
            String color = "text-secondary";

            if (completed) {
                score = (int) Math.round(((double) yesCount / total) * 5);

                if (score >= 4) {
                    message = "High Confidence";
                    color = "text-success";
                } else if (score == 3) {
                    message = "Medium Confidence";
                    color = "text-warning";
                } else {
                    message = "Low Confidence";
                    color = "text-danger";
                }
            }

            scores.add(new OutcomeScoreDTO(
                    outcome.getTitle(),
                    score,
                    color,
                    message,
                    completed
            ));
        }

        return scores;
    }
}