package uk.ac.cf.spring.ase_25_team_2.assessment_item;

import java.util.List;
import java.util.Optional;

public interface AssessmentItemService {
    Optional<AssessmentItem> getQuestionById(Long id);
    long getTotalQuestionsCount();

    // Existing methods you might have
    Long getLastQuestionIdInOutcome(Long outcomeId);
    Optional<AssessmentItem> getNextQuestionInSequence(Long currentQuestionId, Long currentOutcomeId);
    List<AssessmentItem> getAllQuestionsByOutcome(Long outcomeId);

    // NEW METHODS FOR RESULTS PAGE
    String getLastActivityDate(Long userId);
    int getCompletionPercentage(Long userId);

    // Only needed if your ResultsController still calls getCompletedQuestionsCount directly
    long getCompletedQuestionsCount(Long userId);
}
