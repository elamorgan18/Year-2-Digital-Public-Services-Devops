package uk.ac.cf.spring.ase_25_team_2.teams;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDateTime;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Team {

    private Long id;

    @NotBlank(message = "{team.title.notblank}")
    @Size(min = 3, message = "{team.title.sizeSmall}")
    @Size(max = 100, message = "{team.title.sizeBig}")
    private String title;

    @NotBlank(message = "{team.description.notblank}")
    @Size(min = 10, message = "{team.description.sizeSmall}")
    @Size(max = 255, message = "{team.description.sizeBig}")
    private String description;

    private LocalDateTime createdAt = LocalDateTime.now();

    public Team(String title, String description) {
        this.title = title;
        this.description = description;
    }
}
