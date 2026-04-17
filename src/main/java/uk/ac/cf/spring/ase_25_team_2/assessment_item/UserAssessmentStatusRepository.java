package uk.ac.cf.spring.ase_25_team_2.assessment_item;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import uk.ac.cf.spring.ase_25_team_2.users.User;
import java.util.List;

@Repository
public interface UserAssessmentStatusRepository extends JpaRepository<UserAssessmentStatus, UserAssessmentStatusId> {
    List<UserAssessmentStatus> findByUser(User user);
}