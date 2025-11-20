package uk.ac.cf.spring.ase_25_team_2.assessment_item;

import jakarta.persistence.*;

@Entity
@Table(name = "digital_service_standard")
public class DigitalServiceStandard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String description;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}