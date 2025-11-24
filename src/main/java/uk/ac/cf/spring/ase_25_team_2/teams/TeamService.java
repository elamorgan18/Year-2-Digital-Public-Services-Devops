package uk.ac.cf.spring.ase_25_team_2.teams;

import java.util.List;

public interface TeamService {

    List<Team> getAllTeams();

    Team getTeamById(Long id);

    Team createTeam(Team team);

    void deleteTeam(Long id);

    void updateTeam(Team team);
}
