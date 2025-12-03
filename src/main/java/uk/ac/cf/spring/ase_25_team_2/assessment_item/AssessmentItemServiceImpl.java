package uk.ac.cf.spring.ase_25_team_2.assessment_item;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class AssessmentItemServiceImpl implements AssessmentItemService {

    private final AssessmentItemRepository repository;
    private final JdbcTemplate jdbc;

    public AssessmentItemServiceImpl(AssessmentItemRepository repository, JdbcTemplate jdbc) {
        this.repository = repository;
        this.jdbc = jdbc;
    }

    @Override
    public Optional<AssessmentItem> getQuestionById(Long id) {
        return repository.findById(id);
    }

    @Override
    public long getTotalQuestionsCount() {
        return repository.count();
    }

    @Override
    public Long getLastQuestionIdInOutcome(Long outcomeId) {
        String sql = "SELECT MAX(id) FROM assessment_item WHERE outcome_id = ?";
        try {
            return jdbc.queryForObject(sql, Long.class, outcomeId);
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public Optional<AssessmentItem> getNextQuestionInSequence(Long currentQuestionId, Long currentOutcomeId) {
        String sql = "SELECT id FROM assessment_item WHERE outcome_id = ? AND id > ? ORDER BY id ASC LIMIT 1";
        try {
            Long nextId = jdbc.queryForObject(sql, Long.class, currentOutcomeId, currentQuestionId);
            if (nextId != null) {
                return repository.findById(nextId);
            }
        } catch (Exception e) {
            // End of outcome
        }
        return Optional.empty();
    }

    @Override
    public List<AssessmentItem> getAllQuestionsByOutcome(Long outcomeId) {
        String sql = "SELECT id FROM assessment_item WHERE outcome_id = ? ORDER BY id ASC";
        List<Long> ids = jdbc.query(sql, (rs, rowNum) -> rs.getLong("id"), outcomeId);
        if (ids.isEmpty()) return Collections.emptyList();
        return repository.findAllById(ids);
    }

    // --- NEW METHODS ---

    @Override
    public String getLastActivityDate(Long userId) {
        String sql = "SELECT MAX(last_updated) FROM user_assessment_status WHERE user_id = ?";
        try {
            LocalDateTime lastDate = jdbc.queryForObject(sql, LocalDateTime.class, userId);
            if (lastDate == null) return "Never";

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy");
            return lastDate.format(formatter);
        } catch (Exception e) {
            return "Never";
        }
    }

    @Override
    public int getCompletionPercentage(Long userId) {
        long total = repository.count();
        if (total == 0) return 0;
        long completed = getCompletedQuestionsCount(userId);
        return (int) (((double) completed / total) * 100);
    }

    @Override
    public long getCompletedQuestionsCount(Long userId) {
        String sql = "SELECT COUNT(*) FROM user_assessment_status WHERE user_id = ?";
        try {
            Long count = jdbc.queryForObject(sql, Long.class, userId);
            return count != null ? count : 0;
        } catch (Exception e) {
            return 0;
        }
    }
}

