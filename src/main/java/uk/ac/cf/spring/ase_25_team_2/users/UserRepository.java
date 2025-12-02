package uk.ac.cf.spring.ase_25_team_2.users;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Spring Data JPA will auto-implement these
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);

    Optional<User> findByUsername(String username);

    // Custom queries for role management (your registration needs these)
    @Query(value = "SELECT id FROM roles WHERE name = :roleName", nativeQuery = true)
    Long findRoleIdByName(@Param("roleName") String roleName);

    @Modifying
    @Transactional
    @Query(value = "INSERT INTO users_roles (user_id, role_id) VALUES (:userId, :roleId)", nativeQuery = true)
    void addUserRole(@Param("userId") Long userId, @Param("roleId") Long roleId);

    @Query(
            value = "SELECT authority FROM user_authorities WHERE username = :username LIMIT 1",
            nativeQuery = true
    )
    String findAuthorityByUsername(@Param("username") String username);

    @Modifying
    @Transactional
    @Query(
            value = "UPDATE users_roles SET role_id = :roleId WHERE user_id = :userId",
            nativeQuery = true
    )
    void updateUserRole(@Param("userId") Long userId, @Param("roleId") Long roleId);

}