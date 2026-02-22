package uk.ac.cf.spring.ase_25_team_2.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.jdbc.JdbcDaoImpl;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.security.web.authentication.logout.LogoutHandler;
import org.springframework.security.web.csrf.CookieCsrfTokenRepository;
import org.springframework.web.servlet.LocaleResolver;
import uk.ac.cf.spring.ase_25_team_2.users.UserService;

import javax.sql.DataSource;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final DataSource dataSource;
    private final UserService userService;       // 1. Added
    private final LocaleResolver localeResolver; // 2. Added

    // 3. Updated Constructor
    public SecurityConfig(DataSource dataSource, @Lazy UserService userService, LocaleResolver localeResolver) {
        this.dataSource = dataSource;
        this.userService = userService;
        this.localeResolver = localeResolver;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    private static final String[] ENDPOINTS_WHITELIST = {
            "/images/**", "/scripts/**", "/styles/**", "/login/**", "/register/**",
            "/api/theme", "/api/high-contrast", "/api/language"
    };

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
//                // Enforce HTTPS by requiring all requests to use a secure channel.
//                // Any HTTP request is automatically redirected to HTTPS.
//                .requiresChannel(channel -> channel.anyRequest().requiresSecure())
//
//                // Enable HTTP Strict Transport Security (HSTS).
//                // This instructs compliant browsers to always use HTTPS for future requests,
//                // protecting against SSL stripping and protocol downgrade attacks.
//                .headers(headers -> headers
//                        .httpStrictTransportSecurity(hsts -> hsts
//                                .maxAgeInSeconds(31536000)
//                                .includeSubDomains(true)
//                                .preload(true)
//                        )
//                )

                .authorizeHttpRequests(authorize -> authorize
                        .requestMatchers(ENDPOINTS_WHITELIST).permitAll()
                        .requestMatchers("/homepage", "/transferable-skills", "/assessment/dashboard", "/results", "/learning", "/assessment/**", "/personal-details")
                        .hasAuthority("ROLE_USER")
                        .requestMatchers("/manager/homepage", "/teams/manage-my-teams/**")
                        .hasAuthority("ROLE_MANAGER")
                        .requestMatchers("/admin/homepage", "/teams/**", "/admin/assessments/**", "/teams/delete/**")
                        .hasAuthority("ROLE_ADMIN")
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/login")
                        .loginProcessingUrl("/login")
                        .successHandler(authenticationSuccessHandler()) // Calls method below
                        .failureHandler(authenticationFailureHandler())
                )
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .addLogoutHandler(logoutHandler())
                        .logoutSuccessUrl("/login?logout")
                        .permitAll()
                )
                .exceptionHandling(ex -> ex
                        .accessDeniedHandler((request, response, accessDeniedException) -> response.sendRedirect("/access-denied"))
                )
                // enabling csrf within the security config
                .csrf(csrf -> csrf
                        .csrfTokenRepository(CookieCsrfTokenRepository.withHttpOnlyFalse())
                );



        return http.build();
    }

    private LogoutHandler logoutHandler() {
        return new CustomLogoutHandler();
    }

    // 4. Updated Method to pass dependencies
    private AuthenticationSuccessHandler authenticationSuccessHandler() {
        return new CustomAuthenticationSuccessHandler(userService, localeResolver);
    }

    private AuthenticationFailureHandler authenticationFailureHandler() {
        return new CustomAuthenticationFailureHandler();
    }

    @Bean
    public UserDetailsService userDetailsService() {
        JdbcDaoImpl userDetailsDao = new JdbcDaoImpl();
        userDetailsDao.setDataSource(dataSource);
        userDetailsDao.setUsersByUsernameQuery("SELECT username, password, 1 as enabled FROM users WHERE username = ?");
        userDetailsDao.setAuthoritiesByUsernameQuery("SELECT username, authority FROM user_authorities WHERE username = ?");
        return userDetailsDao;
    }
}