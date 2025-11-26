package uk.ac.cf.spring.ase_25_team_2.teams;

import java.util.List;

public interface TeamRepository {

    List<Team> findAll();
    Team findById(Long id);
    void save(Team team);
    void update(Team team);
    void delete(Long id);

}
