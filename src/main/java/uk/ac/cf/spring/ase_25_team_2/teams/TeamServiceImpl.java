package uk.ac.cf.spring.ase_25_team_2.teams;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeamServiceImpl implements TeamService {

    private final TeamRepositoryImpl teamRepository;

    TeamServiceImpl(TeamRepositoryImpl teamRepository) {
        this.teamRepository = teamRepository;
    }

    public List<Team> getAllTeams() {
        return teamRepository.findAll();
    }

    public Team getTeamById(Long id) {
        return teamRepository.findById(id);
    }

    public Team createTeam(Team team) {
        teamRepository.save(team);
        return team;
    }

    public void deleteTeam(Long id) {
        teamRepository.delete(id);
    }


    public void updateTeam(Team team) {
        teamRepository.update(team);
    }
}
