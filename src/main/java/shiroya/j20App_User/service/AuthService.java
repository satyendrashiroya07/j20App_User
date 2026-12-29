package shiroya.j20App_User.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import shiroya.j20App_User.exception.InvalidUserIdOrPassword;
import shiroya.j20App_User.entities.RoleEntity;
import shiroya.j20App_User.entities.UserEntity;
import shiroya.j20App_User.repo.UserRepo;
import shiroya.loggingRequest.LoginRequest;

import java.util.List;

@Service
public class AuthService {

    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(
            UserRepo userRepo,
            PasswordEncoder passwordEncoder,
            JwtService jwtService) {

        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public String userToken(LoginRequest loginRequest) {

        UserEntity user =
                userRepo.getByUserId(loginRequest.getUserId());

        if (user == null ||
                !passwordEncoder.matches(
                        loginRequest.getPassword(),
                        user.getPassword())) {

            throw new InvalidUserIdOrPassword(
                    "Invalid user ID or password"
            );
        }

        String userId = user.getUserId();

        List<String> roles = user.getRoles()
                .stream()
                .map(RoleEntity::getName)
                .toList();

        return jwtService.generateToken(userId, roles);
    }
}