package uk.ac.cf.spring.ase_25_team_2.results;

public class OutcomeScoreDTO {
    private String outcomeTitle;
    private int score; // Out of 5
    private String colorClass; // e.g., text-success, text-secondary
    private String message;
    private boolean completed; // NEW: Tracks if the user finished the assessment

    public OutcomeScoreDTO(String outcomeTitle, int score, String colorClass, String message, boolean completed) {
        this.outcomeTitle = outcomeTitle;
        this.score = score;
        this.colorClass = colorClass;
        this.message = message;
        this.completed = completed;
    }

    public String getOutcomeTitle() { return outcomeTitle; }
    public int getScore() { return score; }
    public String getColorClass() { return colorClass; }
    public String getMessage() { return message; }
    public boolean isCompleted() { return completed; }
}
