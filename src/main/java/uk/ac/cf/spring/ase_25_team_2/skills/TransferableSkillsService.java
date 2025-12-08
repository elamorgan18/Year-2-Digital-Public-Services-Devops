package uk.ac.cf.spring.ase_25_team_2.skills;

import java.util.List;

public interface TransferableSkillsService {
    List<TransferableSkills> getAllSkills();

    // The method to get scores from the DB
    List<ScoredSkillDTO> getScoredSkillsForUser(Long userId);

    List<ScoredSkillDTO> getTeamSkillProfile(Long teamId);
}
