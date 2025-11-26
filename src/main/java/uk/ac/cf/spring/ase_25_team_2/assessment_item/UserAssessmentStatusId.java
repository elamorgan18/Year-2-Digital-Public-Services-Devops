package uk.ac.cf.spring.ase_25_team_2.assessment_item;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
public class UserAssessmentStatusId implements Serializable {
    private Long user; // Maps to User entity in UserAssessmentStatus
    private Long assessmentItem; // Maps to AssessmentItem entity in UserAssessmentStatus
}
