package uk.ac.cf.spring.ase_25_team_2.skills;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import java.util.List;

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
        // Subquery (q): Finds pairs of (user_id, skill_id) where the user has >= 5 'YES' answers.
        // Main Query: Left Joins all skills to this subquery to count the qualified members.
        String sql = """
            SELECT 
                ts.id, 
                ts.title, 
                ts.description, 
                COALESCE(COUNT(q.user_id), 0) as qualified_members_count
            FROM transferable_skills ts
            LEFT JOIN (
                SELECT 
                    tu.user_id, 
                    aits.transferable_skills_id
                FROM team_users tu
                JOIN user_assessment_status uas ON tu.user_id = uas.user_id
                JOIN assessment_item_transferable_skills aits ON uas.assessment_item_id = aits.assessment_item_id
                WHERE tu.team_id = ? 
                  AND uas.status_level = 'YES'
                GROUP BY tu.user_id, aits.transferable_skills_id
                HAVING COUNT(uas.assessment_item_id) >= 5
            ) q ON ts.id = q.transferable_skills_id
            GROUP BY ts.id, ts.title, ts.description
            ORDER BY qualified_members_count DESC, ts.title ASC
        """;

        return jdbc.query(sql, (rs, rowNum) -> new ScoredSkillDTO(
                rs.getLong("id"),
                rs.getString("title"),
                rs.getString("description"),
                // This is now the count of people who "have" the skill
                rs.getInt("qualified_members_count")
        ), teamId);
    }
}
