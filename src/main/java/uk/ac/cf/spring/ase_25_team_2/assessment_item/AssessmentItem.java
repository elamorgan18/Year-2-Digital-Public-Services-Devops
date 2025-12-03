package uk.ac.cf.spring.ase_25_team_2.assessment_item;

import jakarta.persistence.*;
import lombok.Data;
import uk.ac.cf.spring.ase_25_team_2.outcome.Outcome;
import uk.ac.cf.spring.ase_25_team_2.skills.TransferableSkills;
import java.util.Set;

@Entity
@Table(name = "assessment_item")
@Data
public class AssessmentItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String capability;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String description;

    @ManyToOne
    @JoinColumn(name = "outcome_id", nullable = false)
    private Outcome outcome;

    @ManyToMany
    @JoinTable(
            name = "assessment_item_digital_service_standard",
            joinColumns = @JoinColumn(name = "assessment_item_id"),
            inverseJoinColumns = @JoinColumn(name = "digital_service_standard_id")
    )
    private Set<DigitalServiceStandard> standards;

    @ManyToMany
    @JoinTable(
            name = "assessment_item_transferable_skills",
            joinColumns = @JoinColumn(name = "assessment_item_id"),
            inverseJoinColumns = @JoinColumn(name = "transferable_skills_id")
    )
    private Set<TransferableSkills> transferableSkills;
}
