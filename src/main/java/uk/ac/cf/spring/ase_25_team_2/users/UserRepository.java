package uk.ac.cf.spring.ase_25_team_2.users;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);

    // FIX 1: Return Optional<User> to satisfy the Controller
    Optional<User> findByUsername(String username);

    @Query(value = "SELECT id FROM roles WHERE name = :roleName", nativeQuery = true)
    Long findRoleIdByName(@Param("roleName") String roleName);

    @Modifying
    @Transactional
    @Query(value = "INSERT INTO users_roles (user_id, role_id) VALUES (:userId, :roleId)", nativeQuery = true)
    void addUserRole(@Param("userId") Long userId, @Param("roleId") Long roleId);

    // FIX 2: Update this helper to unwrap the Optional (returns null if not found)
    // This satisfies UserServiceImpl which expects a raw User object.
    default User findUserByUsername(String username) {
        return findByUsername(username).orElse(null);
    }
    @Query(value = "SELECT authority FROM user_authorities WHERE username = :username LIMIT 1", nativeQuery = true)
    String findAuthorityByUsername(@Param("username") String username);

    @Modifying
    @Transactional
    @Query(value = "UPDATE user_authorities SET authority = :role WHERE username = :username", nativeQuery = true)
    void updateUserAuthority(@Param("username") String username, @Param("role") String role);
    @Query(
            value = "UPDATE users_roles SET role_id = :roleId WHERE user_id = :userId",
            nativeQuery = true
    )
    void updateUserRole(@Param("userId") Long userId, @Param("roleId") Long roleId);

    @Query(value = "SELECT u.* FROM users u " +
                   "JOIN users_roles ur ON u.id = ur.user_id " +
                   "JOIN roles r ON ur.role_id = r.id " +
                   "WHERE r.name = :roleName " +
                   "ORDER BY u.full_name ASC",
           nativeQuery = true)
    List<User> findUsersByRole(@Param("roleName") String roleName);
}