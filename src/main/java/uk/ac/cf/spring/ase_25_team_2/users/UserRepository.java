package uk.ac.cf.spring.ase_25_team_2.users;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // NEW: Method to find a user by their username for status saving
    Optional<User> findByUsername(String username);
}
