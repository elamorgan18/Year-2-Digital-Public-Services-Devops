package uk.ac.cf.spring.ase_25_team_2.assessment_item;

import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class AssessmentItemServiceImpl implements AssessmentItemService {

    private final AssessmentItemRepository repository;

    public AssessmentItemServiceImpl(AssessmentItemRepository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<AssessmentItem> getQuestionById(Long id) {
        return repository.findById(id);
    }

    @Override
    public long getTotalQuestionsCount() {
        return repository.count();
    }
}

