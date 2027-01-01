package shiroya.j20App_User.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import shiroya.j20App_User.dto.UserRequest;
import shiroya.j20App_User.dto.UserResponse;
import shiroya.j20App_User.entities.UserEntity;
import shiroya.j20App_User.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/v1/users")
public class UserController
{
    private final UserService userService;

    public UserController(UserService userService)
    {
        this.userService = userService;
    }

    @PostMapping("/registration")
    public ResponseEntity<String> controllerCreateUser(
            @Valid @RequestBody UserRequest userRequest)
    {
        userService.serviceCreateUser(userRequest);

        return ResponseEntity.status(HttpStatus.CREATED).body("User created successfully");
    }

    @GetMapping("/id/{userId}")
    @PreAuthorize("hasRole('ADMIN') or #userId == authentication.name")
    public ResponseEntity<UserResponse> getUserDetails(@PathVariable String userId)
    {
       UserResponse user =  userService.getServiceUserDetails(userId);

        return ResponseEntity.status(HttpStatus.OK).body(user);
    }

    @GetMapping("/users")
    @PreAuthorize("hasRole('ADMIN')")
    public List<UserResponse> getUserDetails()
    {
        List<UserResponse> users =  userService.getAllUserDetails();

        return users;
    }


    @PutMapping("/userId")
    @PreAuthorize("hasRole('ADMIN') or #userId == authentication.name")
    public ResponseEntity<String> updateUserDetails(@Valid @RequestBody UserRequest userEntity)
    {
        userService.serviceUpdateUser(userEntity);

        return ResponseEntity.status(HttpStatus.OK).body("User Updated successfully");
    }
}
