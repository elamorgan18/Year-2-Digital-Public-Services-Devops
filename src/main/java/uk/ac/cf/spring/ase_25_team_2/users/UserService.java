package uk.ac.cf.spring.ase_25_team_2.users;

import org.springframework.validation.BindingResult;

public interface UserService {
    void registerNewUser(RegisterUserForm form, BindingResult bindingResult);

    // ADD THIS LINE:
    User findByUsername(String username);
}
