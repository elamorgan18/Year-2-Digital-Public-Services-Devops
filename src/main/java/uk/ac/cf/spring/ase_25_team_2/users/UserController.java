package uk.ac.cf.spring.ase_25_team_2.users;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class UserController {

    private final UserService userService;

    // Constructor injection
    public UserController(UserService userService) {
        this.userService = userService;
    }

     // Serve the registration form.
    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        // Bind an empty form object so Thymeleaf can use th:field="*{...}"
        model.addAttribute("userForm", new RegisterUserForm());
        return "register/register";
    }


     // Handle the registration form submission.
     // Validates the form, checks passwords match, then delegates to UserService
     // to do duplicate checks, hashing and saving.

    @PostMapping("/register")
    public String processRegister(
            @Valid @ModelAttribute("userForm") RegisterUserForm form,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes) {
        System.out.println(">>> processRegister called for username: " + form.getUsername());
        // confirmPassword must match password
        if (!form.getPassword().equals(form.getConfirmPassword())) {
            bindingResult.rejectValue(
                    "confirmPassword",
                    "user.confirmPassword.mismatch",
                    "Passwords do not match"
            );
        }

        // If any validation failed so far, redisplay the form with error messages
        if (bindingResult.hasErrors()) {
            return "register/register";
        }

        // Delegate to the service to further validate/save
        userService.registerNewUser(form, bindingResult);

        // If the service added any errors (e.g. duplicate username/email),
        // serve the form again.
        if (bindingResult.hasErrors()) {
            return "register/register";
        }

        // at this point everything is valid and saved.
        // For now it redirects to /login with a flash success message.
        redirectAttributes.addFlashAttribute(
                "successMessage",
                "Account created – you can now log in."
        );

        return "redirect:/login";
    }


}
