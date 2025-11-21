package uk.ac.cf.spring.ase_25_team_2.info_page;

import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.regex.Pattern;

@Service
public class InfoPageService {

    private final InfoPageRepository repository;

    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");

    public InfoPageService(InfoPageRepository repository) {
        this.repository = repository;
    }

    public boolean save(InfoPage info) {
        if (info == null) return false;
        if (!StringUtils.hasText(info.getName())) return false;
        if (!StringUtils.hasText(info.getEmail())) return false;
        if (!isValidEmail(info.getEmail())) return false;
        if (!StringUtils.hasText(info.getPhoneNumber())) return false;
        if (!isValidUKPhone(info.getPhoneNumber())) return false;
        repository.save(info);
        return true;
    }

    public InfoPage getLatest() {
        return repository.findLatest();
    }

    private boolean isValidEmail(String email) {
        return EMAIL_PATTERN.matcher(email).matches();
    }

    private boolean isValidUKPhone(String phone) {
        if (phone == null) return false;
        String normalized = phone.replaceAll("[\\s()-]+", "");
        if (normalized.startsWith("+")) {
            return normalized.matches("^\\+44\\d{10}$");
        } else {
            return normalized.matches("^0\\d{10}$");
        }
    }
}
