package uk.ac.cf.spring.ase_25_team_2.assessment_item;

import jakarta.persistence.*;
import lombok.Data;
import uk.ac.cf.spring.ase_25_team_2.users.User;
import java.time.LocalDateTime;

@Entity
@Table(name = "user_assessment_status")
@Data
public class UserAssessmentStatus {

    @EmbeddedId
    private UserAssessmentStatusId id = new UserAssessmentStatusId();

    @ManyToOne
    @MapsId("user")
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @MapsId("assessmentItem")
    @JoinColumn(name = "assessment_item_id")
    private AssessmentItem assessmentItem;

    private boolean isComplete;
    private String statusLevel;

    // ADDED: Tracks when the user answered
    @Column(name = "last_updated")
    private LocalDateTime lastUpdated;

    public UserAssessmentStatus() {}

    public UserAssessmentStatus(Long userId, Long assessmentItemId, boolean isComplete, String statusLevel) {
        this.user = new User();
        this.user.setId(userId);
        this.assessmentItem = new AssessmentItem();
        this.assessmentItem.setId(assessmentItemId);
        this.isComplete = isComplete;
        this.statusLevel = statusLevel;
        this.lastUpdated = LocalDateTime.now();
    }
}
