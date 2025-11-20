package uk.ac.cf.spring.ase_25_team_2.info_page;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class InfoPageRepository {

    private final JdbcTemplate jdbcTemplate;

    public InfoPageRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<InfoPage> rowMapper = (rs, rowNum) -> new InfoPage(
            rs.getString("name"),
            rs.getString("email"),
            rs.getString("phone_number")
    );

    public int save(InfoPage info) {
        String sql = "INSERT INTO info_page_submission (name, email, phone_number) VALUES (?, ?, ?)";
        return jdbcTemplate.update(sql, info.getName(), info.getEmail(), info.getPhoneNumber());
    }

    public InfoPage findLatest() {
        String sql = "SELECT name, email, phone_number FROM info_page_submission ORDER BY created_at DESC LIMIT 1";
        try {
            return jdbcTemplate.queryForObject(sql, rowMapper);
        } catch (org.springframework.dao.EmptyResultDataAccessException ex) {
            return null;
        }
    }
}
