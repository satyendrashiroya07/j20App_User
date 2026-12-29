package shiroya.j20App_User.exception;

public class InvalidUserIdOrPassword extends RuntimeException
{
    public InvalidUserIdOrPassword(String message)
    {
        super(message);
    }
}
