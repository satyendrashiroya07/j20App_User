package shiroya.j20App_User.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import shiroya.j20App_User.dto.UserRequest;
import shiroya.j20App_User.dto.UserResponse;
import shiroya.j20App_User.entities.UserEntity;
import shiroya.j20App_User.exception.UserAlreadyExist;
import shiroya.j20App_User.repo.UserRepo;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class UserService
{
    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepo userRepo, PasswordEncoder passwordEncoder)
    {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponse serviceCreateUser(UserRequest userRequest)
    {
        UserResponse user = getServiceUserDetails(userRequest.getUserId());

        if (Objects.nonNull(user))
        {
            throw new UserAlreadyExist("user already Exist");
        }

        try
        {
            UserEntity userEntity = new UserEntity();
            userEntity.setPassword(passwordEncoder.encode(userRequest.getPassword()));
            userEntity.setFirstName(userRequest.getFirstName());
            userEntity.setLastName(userRequest.getLastName());
            userEntity.setEmail(userRequest.getEmail());
            userEntity.setUserId(userRequest.getUserId());
            userEntity.setPhoneNumber(userRequest.getPhoneNumber());
            userEntity.setRoles(userRequest.getRoles());


            UserEntity userEntity1 = userRepo.save(userEntity);
            UserResponse userResponse = new UserResponse();

            userResponse.setFirstName(userEntity1.getFirstName());
            userResponse.setLastName(userEntity1.getLastName());
            userResponse.setEmail(userEntity1.getEmail());
            userResponse.setUserId(userEntity1.getUserId());
            userResponse.setPhoneNumber(userEntity1.getPhoneNumber());
            userResponse.setRoles(userEntity1.getRoles());

            return userResponse;
        }
        catch (Exception e)
        {
            throw new UserAlreadyExist("user Already Exist");
        }
    }

    public UserResponse serviceUpdateUser(UserRequest userRequest)
    {
        UserResponse user = getServiceUserDetails(userRequest.getUserId());

        try
        {
            if(user!=null)
            {
                UserEntity userEntity = new UserEntity();

                userEntity.setPassword(passwordEncoder.encode(userRequest.getPassword()));
                userEntity.setFirstName(userRequest.getFirstName());
                userEntity.setLastName(userRequest.getLastName());
                userEntity.setEmail(userRequest.getEmail());
                userEntity.setUserId(userRequest.getUserId());
                userEntity.setPhoneNumber(userRequest.getPhoneNumber());
                userEntity.setRoles(userRequest.getRoles());
                userEntity.setPassword(passwordEncoder.encode(userRequest.getPassword()));

                UserEntity userEntity1 = userRepo.save(userEntity);

                UserResponse userResponse = new UserResponse();
                userResponse.setFirstName(userEntity1.getFirstName());
                userResponse.setLastName(userEntity1.getLastName());
                userResponse.setEmail(userEntity1.getEmail());
                userResponse.setUserId(userEntity1.getUserId());
                userResponse.setPhoneNumber(userEntity1.getPhoneNumber());
                userResponse.setRoles(userEntity1.getRoles());

                return userResponse;
            }

            return serviceCreateUser(userRequest);
        }
        catch (Exception e)
        {
            throw new RuntimeException(e);
        }
    }

    public UserResponse getServiceUserDetails(String userId)
    {
        UserEntity user = userRepo.getByUserId(userId);

        if(Objects.nonNull(user)){

            UserResponse userResponse = new UserResponse();
            userResponse.setUserId(user.getUserId());
            userResponse.setFirstName(user.getFirstName());
            userResponse.setLastName(user.getLastName());
            userResponse.setEmail(user.getEmail());
            userResponse.setPhoneNumber(user.getPhoneNumber());
            userResponse.setRoles(user.getRoles());

            return userResponse;
        }

        return null;
    }

    public List<UserResponse> getAllUserDetails()
    {
        List<UserEntity> users = userRepo.findAll();
        UserResponse userResponse = new UserResponse();
        List<UserResponse> userList = new ArrayList<>();

        for (UserEntity user : users)
        {
            userResponse.setUserId(user.getUserId());
            userResponse.setFirstName(user.getFirstName());
            userResponse.setLastName(user.getLastName());
            userResponse.setEmail(user.getEmail());
            userResponse.setPhoneNumber(user.getPhoneNumber());
            userResponse.setRoles(user.getRoles());

            userList.add(userResponse);
        }
        return userList;
    }
}
