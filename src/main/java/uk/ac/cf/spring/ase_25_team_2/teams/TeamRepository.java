package uk.ac.cf.spring.ase_25_team_2.teams;

import uk.ac.cf.spring.ase_25_team_2.users.User;

import java.util.List;

public interface TeamRepository {

    List<Team> findAll();
    Team findById(Long id);
    void save(Team team);
    void update(Team team);
    void delete(Long id);

    List<Team> findTeamsByManager(String username);
    List<User> findUsersByTeamId(Long teamId);
    List<User> findUsersNotOnTeam(Long teamId);
    void addUserToTeam(Long teamId, Long userId);
    void removeUserFromTeam(Long teamId, Long userId);
    boolean isManagerOfTeam(Long teamId, String username);

    List<User> findUsersNotOnTeamWithSkill(Long teamId, String skillNameFilter);

    void assignManagerToTeam(Long teamId, Long userId);

    boolean isManagerAlreadyAssigned(Long teamId, Long userId);

    List<User> findManagersByTeamId(Long teamId);

    void removeManagerFromTeam(Long teamId, Long userId);

}
