package uk.ac.cf.spring.ase_25_team_2.skills;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.util.List;

@Repository
public class TransferableSkillsRepositoryImpl implements TransferableSkillsRepository {


    private final JdbcTemplate jdbc;
    private RowMapper<TransferableSkills> skillMapper;

    public TransferableSkillsRepositoryImpl(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
        setSkillMapper();
    }

    private void setSkillMapper() {
        skillMapper = (ResultSet rs, int i) -> new TransferableSkills(
                rs.getLong("id"),
                rs.getString("title"),
                rs.getString("description")
        );
    }

    /**
     * Fetch all skills (id, title, description)
     */
    @Override
    public List<TransferableSkills> findAll() {
        String sql = "SELECT id, title, description FROM transferable_skills ORDER BY id ASC";
        return jdbc.query(sql, skillMapper);
    }


}
