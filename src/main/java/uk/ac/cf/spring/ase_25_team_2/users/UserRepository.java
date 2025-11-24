package uk.ac.cf.spring.ase_25_team_2.users;

public interface UserRepository {

    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
    // Save a new user and return it with id populated
    User save(User user);

    // Find a role id by its name
    Long findRoleIdByName(String roleName);

    // Link a user to a role in users_roles
    void addUserRole(Long userId, Long roleId);
}
