package uk.ac.cf.spring.ase_25_team_2.assessment_item;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserAssessmentStatusRepository extends JpaRepository<UserAssessmentStatus, UserAssessmentStatusId> {
    // Custom query methods can be added here if needed, but JpaRepository handles basic saving.
}
