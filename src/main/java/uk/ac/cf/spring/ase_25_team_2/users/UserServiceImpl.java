package uk.ac.cf.spring.ase_25_team_2.users;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;
import jakarta.transaction.Transactional; // Ensure this import is here

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository,
                           PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void registerNewUser(RegisterUserForm form, BindingResult bindingResult) {
        String username = form.getUsername().trim();
        String email = form.getEmail().trim();
        String telephone = form.getTelephone().trim();

        form.setUsername(username);
        form.setEmail(email);
        form.setTelephone(telephone);

        if (userRepository.existsByUsername(username)) {
            bindingResult.rejectValue("username",
                    "user.username.duplicate",
                    "This username is already taken");
        }

        if (userRepository.existsByEmail(email)) {
            bindingResult.rejectValue("email",
                    "user.email.duplicate",
                    "This email address is already registered");
        }

        if (!form.getPassword().equals(form.getConfirmPassword())) {
            bindingResult.rejectValue("confirmPassword",
                    "user.password.nomatch",
                    "Passwords do not match");
        }

        if (bindingResult.hasErrors()) {
            return;
        }

        String hashedPassword = passwordEncoder.encode(form.getPassword());

        User user = new User(
                username,
                hashedPassword,
                form.getFullName(),
                email,
                telephone
        );

        user = userRepository.save(user);

        Long roleUserId = userRepository.findRoleIdByName("ROLE_USER");

        if (roleUserId != null && user.getId() != null) {
            userRepository.addUserRole(user.getId(), roleUserId);
        }
    }

    @Override
    public User findByUsername(String username) {
        return userRepository.findUserByUsername(username);
    }

    @Override
    @Transactional
    public void updateUserTheme(String username, String theme) {
        User user = userRepository.findUserByUsername(username);
        if (user != null) {
            user.setTheme(theme);
            userRepository.save(user);
        }
    }

    // --- NEW IMPLEMENTATION ---
    @Override
    @Transactional
    public void updateUserHighContrast(String username, Boolean enabled) {
        User user = userRepository.findUserByUsername(username);
        if (user != null) {
            user.setHighContrast(enabled);
            userRepository.save(user);
        }
    }

    @Override
    @Transactional
    public void updateUserLanguage(String username, String language) {
        User user = userRepository.findUserByUsername(username);
        if (user != null) {
            user.setLanguage(language);
            userRepository.save(user);
        }
    }
}
