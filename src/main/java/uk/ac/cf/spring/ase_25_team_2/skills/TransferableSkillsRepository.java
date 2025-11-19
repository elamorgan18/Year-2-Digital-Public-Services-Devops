package uk.ac.cf.spring.ase_25_team_2.skills;


import java.util.List;


public interface TransferableSkillsRepository {

    List<TransferableSkills> findAll();
}
