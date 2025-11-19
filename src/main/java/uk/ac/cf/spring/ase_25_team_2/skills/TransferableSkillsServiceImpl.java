package uk.ac.cf.spring.ase_25_team_2.skills;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransferableSkillsServiceImpl implements TransferableSkillsService {

    private final TransferableSkillsRepository transferableSkillsRepository;

    public TransferableSkillsServiceImpl(TransferableSkillsRepository repository) {
        this.transferableSkillsRepository = repository;
    }


    @Override
    public List<TransferableSkills> getAllSkills() {
        // Full entity (id, title, description)
        return transferableSkillsRepository.findAll();
    }

}
