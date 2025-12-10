package uk.ac.cf.spring.ase_25_team_2.info_page;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import uk.ac.cf.spring.ase_25_team_2.users.User;

import java.util.regex.Pattern;

@Service
public class InfoPageService {

    private final InfoPageRepository repository;
    private final PasswordEncoder passwordEncoder;

    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");

    public InfoPageService(InfoPageRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    public User getForUser(String username) {
        return repository.findByUsername(username);
    }

    public boolean updateUserInfo(String username, User user) {
        if (user == null) return false;
        if (!StringUtils.hasText(user.getFullName())) return false;
        if (!StringUtils.hasText(user.getEmail())) return false;
        if (!isValidEmail(user.getEmail())) return false;
        if (!StringUtils.hasText(user.getTelephone())) return false;
        if (!isValidUKPhone(user.getTelephone())) return false;

        int updated = repository.updateContactInfoByUsername(username, user.getFullName(), user.getEmail(), user.getTelephone());
        return updated > 0;
    }

    // --- UPDATED METHOD: Validates Current Password ---
    public boolean changePassword(String username, String currentPassword, String newPassword) {
        String currentHash = repository.getPasswordHash(username);
        if (currentHash == null) return false;

        // 1. Check if the provided current password matches the DB hash
        if (!passwordEncoder.matches(currentPassword, currentHash)) {
            return false; // Wrong current password
        }

        // 2. Hash and save the new password
        String newHash = passwordEncoder.encode(newPassword);
        return repository.updatePassword(username, newHash) > 0;
    }

    private boolean isValidEmail(String email) {
        return EMAIL_PATTERN.matcher(email).matches();
    }

    private boolean isValidUKPhone(String phone) {
        if (phone == null) return false;
        String normalised = phone.replaceAll("[\\s()-]+", "");
        if (normalised.startsWith("+")) {
            return normalised.matches("^\\+44\\d{10}$");
        } else {
            return normalised.matches("^0\\d{10}$");
        }
    }
}
