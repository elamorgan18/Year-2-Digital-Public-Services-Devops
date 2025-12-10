package uk.ac.cf.spring.ase_25_team_2.teams;

import uk.ac.cf.spring.ase_25_team_2.users.User;

import java.util.List;

public interface TeamService {

    List<Team> getAllTeams();

    Team getTeamById(Long id);

    Team createTeam(Team team);

    void deleteTeam(Long id);

    void updateTeam(Team team);

    List<Team> getTeamsByManager(String username);
    List<User> getTeamMembers(Long teamId);
    List<User> getAvailableUsers(Long teamId);
    void addMember(Long teamId, Long userId);
    void removeMember(Long teamId, Long userId);
    boolean isManager(Long teamId, String username);

    List<User> getAvailableUsersBySkill(Long teamId, String skillName);

    void assignManager(Long teamId, Long userId);

    boolean isManagerAlreadyAssigned(Long teamId, Long userId);

    List<TeamWithManagers> getAllTeamsWithManagers();

    void removeManager(Long teamId, Long userId);
}
