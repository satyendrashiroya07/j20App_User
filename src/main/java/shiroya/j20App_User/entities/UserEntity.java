package shiroya.j20App_User.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@NoArgsConstructor
@AllArgsConstructor
@Entity
@Data
@Table(name="User_Entity")
public class UserEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Required, min 8 chars
    @NotBlank(message = "userId is required")
    @Size(min = 8, max = 100, message = "userId must be at least 8 characters")
    @Column(nullable = false, length = 100)
    private String userId;

    // Required, min 8 chars
    @NotBlank(message = "Password is required")
    @Size(min = 8, max = 100, message = "Password must be at least 8 characters")
    @Column(nullable = false, length = 100)
    private String password;

    // Required, min 2 & max 50 chars
    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 50, message = "Name must be between 2 and 50 characters")
    @Column(name = "first_name", nullable = false, length = 50)
    private String firstName;

    // Not Required, max 50 chars
    @Column(name = "last_name", length = 50)
    private String lastName;

    // Required, unique, valid email format, max 100 chars
    @NotBlank(message = "Email is required")
    @Email(message = "Please provide a valid email address")
    @Size(max = 100, message = "Email cannot exceed 100 characters")
    @Column(name= "email", nullable = false, unique = true, length = 100)
    private String email;

    // Required, 10-digit phone number
    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "^[6-9]\\d{9}$", message = "Invalid 10-digit phone number")
    @Column(name = "phone_number", nullable = false, unique = true, length = 10)
    private String phoneNumber;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "user_roles",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private Set<RoleEntity> roles;
}
