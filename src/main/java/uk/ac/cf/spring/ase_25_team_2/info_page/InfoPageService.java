package uk.ac.cf.spring.ase_25_team_2.info_page;

import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class InfoPageService {

    private final InfoPageRepository repository;

    public InfoPageService(InfoPageRepository repository) {
        this.repository = repository;
    }

    public boolean save(InfoPage info) {
        if (info == null) return false;
        if (!StringUtils.hasText(info.getName())) return false;
        if (!StringUtils.hasText(info.getEmail())) return false;
        repository.save(info);
        return true;
    }

    public InfoPage getLatest() {
        return repository.findLatest();
    }
}
