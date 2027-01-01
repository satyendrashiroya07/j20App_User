package shiroya.j20App_User.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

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

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidation(
            MethodArgumentNotValidException ex) {

        Map<String, Object> errors = new HashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(error ->
                errors.put(error.getField(), error.getDefaultMessage())
        );

        Map<String, Object> response = new HashMap<>();
        response.put("status", 400);
        response.put("message", "Validation failed");
        response.put("errors", errors);

        return ResponseEntity.badRequest().body(response);
    }
}
