package uk.ac.cf.spring.ase_25_team_2.teams;

import org.springframework.stereotype.Service;
import uk.ac.cf.spring.ase_25_team_2.users.User;

import java.util.List;
import java.util.stream.Collectors;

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

    // adding users to teams stuff

    public List<Team> getTeamsByManager(String username) {
        return teamRepository.findTeamsByManager(username);
    }

    public List<User> getTeamMembers(Long teamId) {
        return teamRepository.findUsersByTeamId(teamId);
    }

    public List<User> getAvailableUsers(Long teamId) {
        return teamRepository.findUsersNotOnTeam(teamId);
    }

    public void addMember(Long teamId, Long userId) {
        if (userId == null) {
            throw new IllegalArgumentException("User ID cannot be null");
        }

        teamRepository.addUserToTeam(teamId, userId);
    }

    public void removeMember(Long teamId, Long userId) {
        teamRepository.removeUserFromTeam(teamId, userId);

    }

    public boolean isManager(Long teamId, String username) {
        return teamRepository.isManagerOfTeam(teamId, username);
    }

    public List<User> getAvailableUsersBySkill(Long teamId, String skillName) {
        return teamRepository.findUsersNotOnTeamWithSkill(teamId, skillName);
    }

    public void assignManager(Long teamId, Long userId) {
        teamRepository.assignManagerToTeam(teamId, userId);
    }

    public boolean isManagerAlreadyAssigned(Long teamId, Long userId) {
        return teamRepository.isManagerAlreadyAssigned(teamId, userId);
    }

    public List<TeamWithManagers> getAllTeamsWithManagers() {
        return teamRepository.findAll().stream()
                .map(team -> {
                    List<User> managers = teamRepository.findManagersByTeamId(team.getId());
                    return new TeamWithManagers(team, managers);
                })
                .collect(Collectors.toList());
    }

    public void removeManager(Long teamId, Long userId) {
        teamRepository.removeManagerFromTeam(teamId, userId);
    }
}
