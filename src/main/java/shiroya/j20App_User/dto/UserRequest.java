package shiroya.j20App_User.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Pattern;

import lombok.Getter;
import lombok.Setter;

import shiroya.j20App_User.annotations.UniquePhoneNumber;
import shiroya.j20App_User.entities.RoleEntity;

import java.util.Set;

@Getter
@Setter
public class UserRequest
{
    // Required, min 8 and max 100 characters
    @NotBlank(message = "User ID is required")
    @Size(min = 8, max = 100,
            message = "User ID must be between 8 and 100 characters")
    private String userId;


    // Required, min 8 and max 100 characters
    @NotBlank(message = "Password is required")
    @Size(min = 8, max = 100,
            message = "Password must be between 8 and 100 characters")
    private String password;


    // Required, min 2 and max 50 characters
    @NotBlank(message = "First name is required")
    @Size(min = 2, max = 50,
            message = "First name must be between 2 and 50 characters")
    private String firstName;


    // Optional, max 50 characters
    @Size(max = 50,
            message = "Last name cannot exceed 50 characters")
    private String lastName;


    // Required, valid email format
    @NotBlank(message = "Email is required")
    @Email(message = "Please provide a valid email address")
    @Size(max = 100,
            message = "Email cannot exceed 100 characters")
    private String email;


    // Required, valid Indian 10-digit mobile number
    @NotBlank(message = "Phone number is required")
    @Pattern(
            regexp = "^[6-9]\\d{9}$",
            message = "Invalid 10-digit phone number"
    )
    @UniquePhoneNumber
    private String phoneNumber;


    // Role IDs instead of exposing JPA entities in the DTO
    private Set<RoleEntity> roles;
}

