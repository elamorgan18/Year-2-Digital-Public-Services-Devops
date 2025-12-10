package uk.ac.cf.spring.ase_25_team_2.teams;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import uk.ac.cf.spring.ase_25_team_2.users.User;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TeamWithManagers {
    private Team team;
    private List<User> managers;

    public String getManagerNames() {
        if (managers == null || managers.isEmpty()) {
            return "None assigned";
        }
        return managers.stream()
                .map(User::getFullName)
                .reduce((a, b) -> a + ", " + b)
                .orElse("None assigned");
    }
}
