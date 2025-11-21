package uk.ac.cf.spring.ase_25_team_2.security;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.jdbc.JdbcDaoImpl;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

import javax.sql.DataSource;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final DataSource dataSource;

    public SecurityConfig(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    private static final String[] ENDPOINTS_WHITELIST = {
            "/images/**",
            "/scripts/**",
            "/styles/**",
            "/login/**"


    };

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(request -> request
                        .requestMatchers(ENDPOINTS_WHITELIST).permitAll()
                        .anyRequest().authenticated())
                .formLogin(form -> form
                        .loginPage("/login")
                        .loginProcessingUrl("/login")
                        .successHandler(authenticationSuccessHandler()))


        ;
        return http.build();
    }

    private AuthenticationSuccessHandler authenticationSuccessHandler() {
        return new CustomAuthenticationSuccessHandler();
    }

    @Bean
    public UserDetailsService userDetailsService() {
        // Initialise JdbcDaoImpl and give it access to the DataSource.
        JdbcDaoImpl userDetailsDao = new JdbcDaoImpl();
        userDetailsDao.setDataSource(dataSource);


        userDetailsDao.setUsersByUsernameQuery(
                "SELECT username, password, 1 as enabled FROM users WHERE username = ?"
        );


        userDetailsDao.setAuthoritiesByUsernameQuery(
                "SELECT username, authority FROM user_authorities WHERE username = ?"
        );

        return userDetailsDao;
    }

}
