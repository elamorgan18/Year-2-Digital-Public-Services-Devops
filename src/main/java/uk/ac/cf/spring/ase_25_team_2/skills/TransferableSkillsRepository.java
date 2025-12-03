package uk.ac.cf.spring.ase_25_team_2.skills;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TransferableSkillsRepository extends JpaRepository<TransferableSkills, Long> {
}
