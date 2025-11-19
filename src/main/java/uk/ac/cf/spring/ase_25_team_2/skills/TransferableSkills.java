package uk.ac.cf.spring.ase_25_team_2.skills;


import lombok.Data;

@Data
public class TransferableSkills {

    private long id;

    private String title;

    private String description;

    public TransferableSkills(long id, String title, String description) {
        this.id = id;
        this.title = title;
        this.description = description;
    }

}
