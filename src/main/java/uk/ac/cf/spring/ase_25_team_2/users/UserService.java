package uk.ac.cf.spring.ase_25_team_2.users;

import org.springframework.validation.BindingResult;

public interface UserService {
    void registerNewUser(RegisterUserForm form, BindingResult bindingResult);
    User findByUsername(String username);
    void updateUserTheme(String username, String theme);

    // --- NEW METHOD ---
    void updateUserHighContrast(String username, Boolean enabled);
}
