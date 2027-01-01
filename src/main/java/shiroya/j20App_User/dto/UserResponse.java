package shiroya.j20App_User.dto;

import lombok.Getter;
import lombok.Setter;
import shiroya.j20App_User.entities.RoleEntity;

import java.util.Set;

@Getter
@Setter
public class UserResponse {

    private String userId;

    private String firstName;

    private String lastName;

    private String email;

    private String phoneNumber;

    private Set<RoleEntity> roles;
}

