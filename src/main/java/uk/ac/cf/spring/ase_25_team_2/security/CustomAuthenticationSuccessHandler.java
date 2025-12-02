package uk.ac.cf.spring.ase_25_team_2.security;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

import java.io.IOException;

public class CustomAuthenticationSuccessHandler implements AuthenticationSuccessHandler {
    public void onAuthenticationSuccess(final HttpServletRequest request, final HttpServletResponse response, final Authentication authentication)
            throws IOException, ServletException {

        System.out.println("Authentication Success Handler: " + authentication.getName());

        // Get first user role
        String role = authentication.getAuthorities()
                .stream()
                .map(GrantedAuthority::getAuthority)
                .findFirst()
                .orElse("");

        // Redirect depending on role
        if (role.equals("ROLE_MANAGER")) {
            response.sendRedirect("/teams/manage-my-teams");
        } else if (role.equals("ROLE_ADMIN")) {
            response.sendRedirect("/admin/homepage");
        } else {
            response.sendRedirect("/homepage");
        }
    }
}
