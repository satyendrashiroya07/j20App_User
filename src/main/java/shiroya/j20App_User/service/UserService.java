package shiroya.j20App_User.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import shiroya.j20App_User.entities.UserEntity;
import shiroya.j20App_User.exception.UserAlreadyExist;
import shiroya.j20App_User.repo.UserRepo;

import java.util.List;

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

    public UserEntity serviceCreateUser(UserEntity userEntity)
    {
        UserEntity user = getServiceUserDetails(userEntity.getUserId());

        if (user !=null)
        {
            throw new UserAlreadyExist("user already Exist");
        }

        userEntity.setPassword(passwordEncoder.encode(userEntity.getPassword()));

        try
        {
            return userRepo.save(userEntity);
        }
        catch (Exception e)
        {
            throw new UserAlreadyExist("user Already Exist");
        }
    }

    public UserEntity serviceUpdateUser(UserEntity userEntity)
    {
        UserEntity user = getServiceUserDetails(userEntity.getUserId());

        if(user!=null)
        {
            userEntity.setPassword(passwordEncoder.encode(userEntity.getPassword()));
        }
        else {
            throw new RuntimeException("User not exist");
        }

        try
        {
            return userRepo.save(userEntity);
        }
        catch (Exception e)
        {
            throw new RuntimeException(e);
        }
    }

    public UserEntity getServiceUserDetails(String userId)
    {
        return userRepo.getByUserId(userId);
    }

    public List<UserEntity> getAllUserDetails()
    {
        List<UserEntity> users = userRepo.findAll();

        return users;
    }
}
