package uk.ac.cf.spring.ase_25_team_2.assessment_item;

import jakarta.persistence.*;
import lombok.Getter;
import uk.ac.cf.spring.ase_25_team_2.outcome.Outcome;
import java.util.Set;

@Entity
@Table(name = "assessment_item")
public class AssessmentItem {

    // Getters and Setters (omitted for brevity, assume they are correct)
    @Getter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Getter
    private String title;
    private String capability;

    @Getter
    @Column(columnDefinition = "TEXT", nullable = false)
    private String description;

    // REVERTED FIX: Using default Lazy Fetching to avoid potential conflicts
    @Getter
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

    public AssessmentItem() {}
}
