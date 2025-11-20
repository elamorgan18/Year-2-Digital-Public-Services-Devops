package uk.ac.cf.spring.ase_25_team_2.assessment_item;

import java.util.Optional;

public interface AssessmentItemService {
    Optional<AssessmentItem> getQuestionById(Long id);
    long getTotalQuestionsCount();
}
