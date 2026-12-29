package shiroya.j20App_User.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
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
            @Valid @RequestBody UserEntity userEntity)
    {
        userService.serviceCreateUser(userEntity);

        return ResponseEntity.status(HttpStatus.CREATED).body("User created successfully");
    }

    @GetMapping("/id/{userId}")
    @PreAuthorize("hasRole('ADMIN') or #userId == authentication.name")
    public ResponseEntity<UserEntity> getUserDetails(@PathVariable String userId)
    {
       UserEntity user =  userService.getServiceUserDetails(userId);

        return ResponseEntity.status(HttpStatus.OK).body(user);
    }

    @GetMapping("/users")
    @PreAuthorize("hasRole('ADMIN')")
    public List<UserEntity> getUserDetails()
    {
        List<UserEntity> users =  userService.getAllUserDetails();

        return users;
    }


    @PutMapping("/userId")
    @PreAuthorize("hasRole('ADMIN') or #userId == authentication.name")
    public ResponseEntity<String> updateUserDetails(@Valid @RequestBody UserEntity userEntity)
    {
        userService.serviceUpdateUser(userEntity);

        return ResponseEntity.status(HttpStatus.OK).body("User Updated successfully");
    }
}
