package shiroya.j20App_User.exception;

public class UserAlreadyExist extends RuntimeException{
    public UserAlreadyExist(String message)
    {
        super(message);
    }
}
