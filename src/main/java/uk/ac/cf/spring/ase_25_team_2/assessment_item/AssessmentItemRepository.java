package uk.ac.cf.spring.ase_25_team_2.assessment_item;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface AssessmentItemRepository extends JpaRepository<AssessmentItem, Long> {

    // Finds the very first question item (used for safety/ID check)
    Optional<AssessmentItem> findFirstByOutcomeIdOrderByIdAsc(Long outcomeId);

    // CRITICAL: Fetch ALL questions for a specific outcome, maintaining their sequence
    List<AssessmentItem> findByOutcomeIdOrderByIdAsc(Long outcomeId);
}
