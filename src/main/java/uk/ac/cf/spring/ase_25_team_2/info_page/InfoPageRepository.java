package uk.ac.cf.spring.ase_25_team_2.info_page;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import uk.ac.cf.spring.ase_25_team_2.users.User;

@Repository
public class InfoPageRepository {

    private final JdbcTemplate jdbcTemplate;

    public InfoPageRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<User> rowMapper = (rs, rowNum) -> {
        User user = new User();
        user.setFullName(rs.getString("full_name"));
        user.setEmail(rs.getString("email"));
        user.setTelephone(rs.getString("telephone"));
        return user;
    };

    public User findByUsername(String username) {
        String sql = "SELECT full_name, email, telephone FROM users WHERE username = ?";
        try {
            return jdbcTemplate.queryForObject(sql, rowMapper, username);
        } catch (org.springframework.dao.EmptyResultDataAccessException ex) {
            return null;
        }
    }

    public int updateContactInfoByUsername(String username, String name, String email, String telephone) {
        String sql = "UPDATE users SET full_name = ?, email = ?, telephone = ? WHERE username = ?";
        return jdbcTemplate.update(sql, name, email, telephone, username);
    }

    // --- NEW METHODS FOR PASSWORD CHANGE ---

    public String getPasswordHash(String username) {
        String sql = "SELECT password FROM users WHERE username = ?";
        try {
            return jdbcTemplate.queryForObject(sql, String.class, username);
        } catch (org.springframework.dao.EmptyResultDataAccessException ex) {
            return null;
        }
    }

    public int updatePassword(String username, String newEncodedPassword) {
        String sql = "UPDATE users SET password = ? WHERE username = ?";
        return jdbcTemplate.update(sql, newEncodedPassword, username);
    }
}
