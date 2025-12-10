package uk.ac.cf.spring.ase_25_team_2.security;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.LocaleResolver;
import uk.ac.cf.spring.ase_25_team_2.users.User;
import uk.ac.cf.spring.ase_25_team_2.users.UserService;

import java.io.IOException;
import java.util.Locale;

@Component
public class CustomAuthenticationSuccessHandler implements AuthenticationSuccessHandler {

    private final UserService userService;
    private final LocaleResolver localeResolver;

    // Constructor Injection
    public CustomAuthenticationSuccessHandler(@Lazy UserService userService, LocaleResolver localeResolver) {
        this.userService = userService;
        this.localeResolver = localeResolver;
    }

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException, ServletException {

        System.out.println("Login Success: " + authentication.getName());

        // 1. Load User Preference
        String username = authentication.getName();
        User user = userService.findByUsername(username);

        // 2. Set Language if saved
        if (user != null && user.getLanguage() != null) {
            Locale locale = new Locale(user.getLanguage());
            localeResolver.setLocale(request, response, locale);
        }

        // 3. Redirect logic
        String role = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .findFirst()
                .orElse("");

        if (role.equals("ROLE_MANAGER")) {
            response.sendRedirect("/teams/manage-my-teams");
        } else if (role.equals("ROLE_ADMIN")) {
            response.sendRedirect("/admin/homepage");
        } else {
            response.sendRedirect("/homepage");
        }
    }
}
