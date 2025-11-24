package uk.ac.cf.spring.ase_25_team_2.users;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;
import jakarta.persistence.*; // ADDED IMPORT

import java.time.LocalDateTime;

@Entity // <-- Marks class as a JPA entity
@Table(name = "users") // <-- Maps to the 'users' table
@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id // <-- Primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // <-- Auto-increment
    private Long id;

    @NotBlank(message = "{user.username.notblank}")
    @Size(min = 8, message = "{user.username.size}")
    private String username;

    @NotBlank(message = "{user.password.notblank}")
    @Size(min = 8, message = "{user.password.size}")
    private String password;

    @NotBlank(message = "{user.fullname.notblank}")
    @Column(name = "full_name") // <-- FIXED: Explicitly map to the new snake_case column
    private String fullName;

    @NotBlank(message = "{user.email.notblank}")
    @Email(message = "{user.email.invalid}")
    private String email;


    @NotBlank(message = "{user.telephone.notblank}")
    @Pattern(
            regexp = "^(\\+44\\s?7\\d{3}\\s?\\d{6}|0\\s?7\\d{3}\\s?\\d{6})$",
            message = "{user.telephone.invalid}"
    )
    private String telephone; // <-- Removed @Column, relies on default 'telephone'

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();


    public User(String username, String password, String fullName, String email, String telephone) {
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.email = email;
        this.telephone = telephone;
    }
}