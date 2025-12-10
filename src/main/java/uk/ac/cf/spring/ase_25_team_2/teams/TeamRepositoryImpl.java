package uk.ac.cf.spring.ase_25_team_2.teams;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import uk.ac.cf.spring.ase_25_team_2.users.User;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.util.List;

@Repository
public class TeamRepositoryImpl implements TeamRepository {

    private final JdbcTemplate jdbc;
    private RowMapper<Team> teamMapper;
    private final RowMapper<User> userMapper;

    public TeamRepositoryImpl(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
        this.teamMapper = createTeamMapper();
        this.userMapper = createUserMapper();

    }

    private RowMapper<Team> createTeamMapper() {
        return (ResultSet rs, int rowNum) -> {
            Team team = new Team();
            team.setId(rs.getLong("id"));
            team.setTitle(rs.getString("title"));
            team.setDescription(rs.getString("description"));
            team.setCreatedAt(rs.getTimestamp("date_created").toLocalDateTime());
            return team;
        };
    }

    private RowMapper<User> createUserMapper() {
        return (ResultSet rs, int rowNum) -> {
            User user = new User();
            user.setId(rs.getLong("id"));
            user.setUsername(rs.getString("username"));
            user.setPassword(rs.getString("password"));
            user.setFullName(rs.getString("full_name")); // Matches DB column 'full_name'
            user.setEmail(rs.getString("email"));
            user.setTelephone(rs.getString("telephone"));
            return user;
        };
    }

    @Override
    public List<Team> findAll() {
        String sql = "SELECT id, title, description, date_created FROM teams";
        return jdbc.query(sql, teamMapper);
    }

    @Override
    public Team findById(Long id) {
        String sql = "SELECT id, title, description, date_created FROM teams WHERE id = ?";
        return jdbc.queryForObject(sql, teamMapper, id);
    }

    @Override
    public void save(Team team) {
        String sql = "INSERT INTO teams (title, description) VALUES (?, ?)";
        jdbc.update(sql, team.getTitle(), team.getDescription());
    }

    @Override
    public void update(Team team) {
        String sql = "UPDATE teams SET title = ?, description = ? WHERE id = ?";
        jdbc.update(sql, team.getTitle(), team.getDescription(), team.getId());
    }

    @Override
    public void delete(Long id) {
        String sql = "DELETE FROM teams WHERE id = ?";
        jdbc.update(sql, id);
    }

    // Adding user to teams methods

    @Override
    public List<Team> findTeamsByManager(String username) {
        String sql = """
                SELECT t.* FROM teams t 
                JOIN team_managers tm ON t.id = tm.team_id 
                JOIN users u ON tm.user_id = u.id 
                WHERE u.username = ?
                """;
        return jdbc.query(sql, teamMapper, username);
    }

    @Override
    public List<User> findUsersByTeamId(Long teamId) {
        String sql = """
                SELECT u.* FROM users u 
                JOIN team_users tu ON u.id = tu.user_id 
                WHERE tu.team_id = ?
                """;
        return jdbc.query(sql, userMapper, teamId);
    }

    @Override
    public List<User> findUsersNotOnTeam(Long teamId) {
        String sql = """
                SELECT * FROM users WHERE id NOT IN 
                (SELECT user_id FROM team_users WHERE team_id = ?)
                ORDER BY full_name ASC
                """;
        return jdbc.query(sql, userMapper, teamId);
    }

    @Override
    public void addUserToTeam(Long teamId, Long userId) {
        String sql = "INSERT INTO team_users (team_id, user_id) VALUES (?, ?)";
        jdbc.update(sql, teamId, userId);
    }

    @Override
    public void removeUserFromTeam(Long teamId, Long userId) {
        String sql = "DELETE FROM team_users WHERE team_id = ? AND user_id = ?";
        jdbc.update(sql, teamId, userId);
    }

    @Override
    public boolean isManagerOfTeam(Long teamId, String username) {
        String sql = """
                SELECT COUNT(*) FROM team_managers tm 
                JOIN users u ON tm.user_id = u.id 
                WHERE tm.team_id = ? AND u.username = ?
                """;
        Integer count = jdbc.queryForObject(sql, Integer.class, teamId, username);
        return count != null && count > 0;
    }

    @Override
    public List<User> findUsersNotOnTeamWithSkill(Long teamId, String skillNameFilter) {
        String sql = """
            SELECT u.*
            FROM users u
            WHERE u.id NOT IN (
                -- Exclude users already in the team
                SELECT user_id FROM team_users WHERE team_id = ?
            )
            AND u.id IN (
                -- Include users who have >= 5 points for the matching skill
                SELECT uas.user_id
                FROM user_assessment_status uas
                JOIN assessment_item_transferable_skills aits ON uas.assessment_item_id = aits.assessment_item_id
                JOIN transferable_skills ts ON aits.transferable_skills_id = ts.id
                WHERE uas.status_level = 'YES'
                  AND ts.title LIKE ? -- Filter by skill name input
                GROUP BY uas.user_id, ts.id
                HAVING COUNT(uas.assessment_item_id) >= 5 -- The 5-point threshold
            )
            ORDER BY u.full_name ASC
        """;

        // wildcard for partial matching (e.g "comm" finds "Communication")
        String searchTerm = "%" + skillNameFilter + "%";

        return jdbc.query(sql, userMapper, teamId, searchTerm);
    }

    @Override
    public void assignManagerToTeam(Long teamId, Long userId) {
        String sql = "INSERT INTO team_managers (team_id, user_id) VALUES (?, ?) " +
                     "ON DUPLICATE KEY UPDATE team_id = team_id";
        jdbc.update(sql, teamId, userId);
    }

    @Override
    public boolean isManagerAlreadyAssigned(Long teamId, Long userId) {
        String sql = """
                SELECT COUNT(*) FROM team_managers
                WHERE team_id = ? AND user_id = ?
                """;
        Integer count = jdbc.queryForObject(sql, Integer.class, teamId, userId);
        return count != null && count > 0;
    }

    @Override
    public List<User> findManagersByTeamId(Long teamId) {
        String sql = """
                SELECT u.* FROM users u
                JOIN team_managers tm ON u.id = tm.user_id
                WHERE tm.team_id = ?
                ORDER BY u.full_name ASC
                """;
        return jdbc.query(sql, userMapper, teamId);
    }

    @Override
    public void removeManagerFromTeam(Long teamId, Long userId) {
        String sql = "DELETE FROM team_managers WHERE team_id = ? AND user_id = ?";
        jdbc.update(sql, teamId, userId);
    }
}

