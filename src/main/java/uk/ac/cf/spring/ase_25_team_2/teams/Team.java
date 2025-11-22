package uk.ac.cf.spring.ase_25_team_2.teams;

import lombok.*;

import java.time.LocalDateTime;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Team {

    private Long id;

    private String title;

    private String description;

    private LocalDateTime createdAt = LocalDateTime.now();

    public Team(String title, String description) {
        this.title = title;
        this.description = description;
    }
}
