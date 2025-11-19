package uk.ac.cf.spring.ase_25_team_2.assessment_item;

import jakarta.persistence.*;
import uk.ac.cf.spring.ase_25_team_2.outcome.Outcome;
import java.util.Set;

@Entity
@Table(name = "assessment_item")
public class AssessmentItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String capability;

    @Column(columnDefinition = "TEXT")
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

    public AssessmentItem() {}

    // Getters and Setters (omitted for brevity)
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getCapability() { return capability; }
    public Outcome getOutcome() { return outcome; }
}
