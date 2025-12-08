package uk.ac.cf.spring.ase_25_team_2.skills;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransferableSkillsRepository extends JpaRepository<TransferableSkills, Long> {


    // query to get all skills within a team
    // Subquery (q): Finds pairs of (user_id, skill_id) where the user has >= 5 'YES' answers.
    // Main Query: Left Joins all skills to this subquery to count the qualified members.
    @Query(value = """
        SELECT 
            ts.id, 
            ts.title, 
            ts.description, 
            COALESCE(COUNT(q.user_id), 0) as score
        FROM transferable_skills ts
        LEFT JOIN (
            SELECT 
                tu.user_id, 
                aits.transferable_skills_id
            FROM team_users tu
            JOIN user_assessment_status uas ON tu.user_id = uas.user_id
            JOIN assessment_item_transferable_skills aits ON uas.assessment_item_id = aits.assessment_item_id
            WHERE tu.team_id = :teamId 
              AND uas.status_level = 'YES'
            GROUP BY tu.user_id, aits.transferable_skills_id
            HAVING COUNT(uas.assessment_item_id) >= 5
        ) q ON ts.id = q.transferable_skills_id
        GROUP BY ts.id, ts.title, ts.description
        ORDER BY score DESC, ts.title ASC
    """, nativeQuery = true)
    List<SkillScoreProjection> findTeamSkillProfile(@Param("teamId") Long teamId);
}

