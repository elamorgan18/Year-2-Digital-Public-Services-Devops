package uk.ac.cf.spring.ase_25_team_2.users;

public interface UserRepository {

    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
    void save(User user);

}
