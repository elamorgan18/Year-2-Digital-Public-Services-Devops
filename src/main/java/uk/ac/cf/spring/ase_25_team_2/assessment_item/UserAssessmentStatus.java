package uk.ac.cf.spring.ase_25_team_2.assessment_item;

import jakarta.persistence.*;
import lombok.Data;
import uk.ac.cf.spring.ase_25_team_2.users.User;

@Entity
@Table(name = "user_assessment_status")
@Data
@IdClass(UserAssessmentStatusId.class)
public class UserAssessmentStatus {

    @Id
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @Id
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assessment_item_id")
    private AssessmentItem assessmentItem;

    private boolean isComplete;

    private String statusLevel;

    public UserAssessmentStatus() {
        this.isComplete = false;
    }
}
