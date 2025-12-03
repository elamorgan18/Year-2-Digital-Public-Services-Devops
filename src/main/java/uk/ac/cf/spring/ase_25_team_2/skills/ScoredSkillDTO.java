package uk.ac.cf.spring.ase_25_team_2.skills;

import lombok.Data;

@Data
public class ScoredSkillDTO {
    private Long id;
    private String title;
    private String description;
    private int score;

    public ScoredSkillDTO(Long id, String title, String description, int score) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.score = score;
    }
}
