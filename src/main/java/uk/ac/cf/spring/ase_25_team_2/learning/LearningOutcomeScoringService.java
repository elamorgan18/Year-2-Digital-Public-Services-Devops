package uk.ac.cf.spring.ase_25_team_2.learning;

import org.springframework.stereotype.Service;
import uk.ac.cf.spring.ase_25_team_2.assessment_item.*;
import uk.ac.cf.spring.ase_25_team_2.outcome.Outcome;
import uk.ac.cf.spring.ase_25_team_2.outcome.OutcomeRepository;
import uk.ac.cf.spring.ase_25_team_2.results.OutcomeScoreDTO;
import uk.ac.cf.spring.ase_25_team_2.users.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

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

        List<UserAssessmentStatus> allStatuses = statusRepository.findByUser(user);
        Map<Long, UserAssessmentStatus> statusMap = allStatuses.stream()
                .collect(Collectors.toMap(s -> s.getId().getAssessmentItem(), s -> s));

        for (Outcome outcome : outcomes) {
            List<AssessmentItem> questions =
                    assessmentItemRepository.findByOutcomeIdOrderByIdAsc(outcome.getId());

            int total = questions.size();
            int yesCount = 0;
            int answered = 0;

            for (AssessmentItem q : questions) {
                UserAssessmentStatus status = statusMap.get(q.getId());

                if (status != null) {
                    answered++;
                    if ("Yes".equalsIgnoreCase(status.getStatusLevel())) {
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