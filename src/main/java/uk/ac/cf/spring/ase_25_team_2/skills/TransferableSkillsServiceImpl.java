package uk.ac.cf.spring.ase_25_team_2.skills;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TransferableSkillsServiceImpl implements TransferableSkillsService {

    private final TransferableSkillsRepository transferableSkillsRepository;
    private final JdbcTemplate jdbc;

    public TransferableSkillsServiceImpl(TransferableSkillsRepository transferableSkillsRepository, JdbcTemplate jdbc) {
        this.transferableSkillsRepository = transferableSkillsRepository;
        this.jdbc = jdbc;
    }

    @Override
    public List<TransferableSkills> getAllSkills() {
        return transferableSkillsRepository.findAll();
    }

    @Override
    public List<ScoredSkillDTO> getScoredSkillsForUser(Long userId) {
        String sql = """
            SELECT 
                ts.id, 
                ts.title, 
                ts.description, 
                COALESCE(COUNT(uas.user_id), 0) as score
            FROM transferable_skills ts
            LEFT JOIN assessment_item_transferable_skills aits ON ts.id = aits.transferable_skills_id
            LEFT JOIN user_assessment_status uas 
                ON aits.assessment_item_id = uas.assessment_item_id 
                AND uas.user_id = ? 
                AND uas.status_level = 'YES'
            GROUP BY ts.id, ts.title, ts.description
            ORDER BY score DESC, ts.title ASC
        """;

        return jdbc.query(sql, (rs, rowNum) -> new ScoredSkillDTO(
                rs.getLong("id"),
                rs.getString("title"),
                rs.getString("description"),
                rs.getInt("score")
        ), userId);
    }

    @Override
    public List<ScoredSkillDTO> getTeamSkillProfile(Long teamId) {
        // Call the repository method
        List<SkillScoreProjection> results = transferableSkillsRepository.findTeamSkillProfile(teamId);

        // Convert the projection to the DTO
        return results.stream()
                .map(s -> new ScoredSkillDTO(
                        s.getId(),
                        s.getTitle(),
                        s.getDescription(),
                        s.getScore()
                ))
                .collect(Collectors.toList());
    }
}
