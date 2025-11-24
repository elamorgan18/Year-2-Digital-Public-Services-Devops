package uk.ac.cf.spring.ase_25_team_2.skills;


import lombok.Data;
import jakarta.persistence.*; // ADDED IMPORT

@Entity // <-- ADDED: Marks this class as a managed database entity
@Table(name = "transferable_skills") // <-- ADDED: Maps to the correct table name
@Data
public class TransferableSkills {

    @Id // <-- ADDED: Primary Key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // <-- ADDED: Auto-increment
    private long id;

    private String title;

    private String description;

    // Required default constructor for JPA
    public TransferableSkills() {
    }

    public TransferableSkills(long id, String title, String description) {
        this.id = id;
        this.title = title;
        this.description = description;
    }
}
