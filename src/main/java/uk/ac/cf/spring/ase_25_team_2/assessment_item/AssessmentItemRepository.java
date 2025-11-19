package uk.ac.cf.spring.ase_25_team_2.assessment_item;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface AssessmentItemRepository extends JpaRepository<AssessmentItem, Long> {

    // Find the very first question item associated with an assessment topic (Outcome)
    Optional<AssessmentItem> findFirstByOutcomeIdOrderByIdAsc(Long outcomeId);

    // Fetch all items for a specific outcome, ordered by ID (ensures sequential flow)
    List<AssessmentItem> findByOutcomeIdOrderByIdAsc(Long outcomeId);
}
