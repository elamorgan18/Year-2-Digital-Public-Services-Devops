package uk.ac.cf.spring.ase_25_team_2.outcome;

public class AssessmentDashboardItemDTO {
    private String title;
    private Long startId;
    private Long outcomeId;
    private String status; // NEW FIELD

    public AssessmentDashboardItemDTO(String title, Long startId, Long outcomeId, String status) { // UPDATED CONSTRUCTOR
        this.title = title;
        this.startId = startId;
        this.outcomeId = outcomeId;
        this.status = status; // SET NEW FIELD
    }

    public String getTitle() { return title; }
    public Long getStartId() { return startId; }
    public Long getOutcomeId() { return outcomeId; }
    public String getStatus() { return status; } // NEW GETTER
}
