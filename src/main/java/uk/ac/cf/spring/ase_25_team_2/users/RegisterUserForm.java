package uk.ac.cf.spring.ase_25_team_2.users;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

/**
 Form object for registering new users.
 This is intentionally separate from User.java because
 itt includes confirmPassword (not stored in DB),
 includes UI-level validation rules,
 */
@Getter
@Setter
public class RegisterUserForm {

    @NotBlank(message = "{user.username.notblank}")
    @Size(min = 8, message = "{user.username.size}")
    private String username;

    @NotBlank(message = "{user.fullname.notblank}")
    private String fullName;

    @NotBlank(message = "{user.email.notblank}")
    @Email(message = "{user.email.invalid}")
    private String email;

    @NotBlank(message = "{user.telephone.notblank}")
    @Pattern(
            regexp = "^(\\+44\\s?7\\d{3}\\s?\\d{6}|0\\s?7\\d{3}\\s?\\d{6})$",
            message = "{user.telephone.invalid}"
    )
    private String telephone;

    @NotBlank(message = "{user.password.notblank}")
    @Size(min = 8, message = "{user.password.size}")
    @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^A-Za-z0-9]).{8,}$",
            message = "{user.password.pattern}"
    )
    private String password;

    @NotBlank(message = "{user.password.notblank}")
    private String confirmPassword;
}
