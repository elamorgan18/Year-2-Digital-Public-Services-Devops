package uk.ac.cf.spring.ase_25_team_2.teams;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.util.List;

@Repository
public class TeamRepositoryImpl implements TeamRepository {

    private final JdbcTemplate jdbc;
    private RowMapper<Team> teamMapper;

    public TeamRepositoryImpl(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
        this.teamMapper = createTeamMapper();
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
}

