package shiroya.j20App_User.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler
{
    @ExceptionHandler(InvalidUserIdOrPassword.class)
    public ResponseEntity<String> InvalidUserIdOrPassword(RuntimeException ex)
    {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Wrong UserId Or Passward");
    }

    @ExceptionHandler(UserAlreadyExist.class)
    public ResponseEntity<String> UserAlreadyExist(RuntimeException ex)
    {
        return ResponseEntity.status(HttpStatus.CONFLICT).body("User Already Exist");
    }
}
