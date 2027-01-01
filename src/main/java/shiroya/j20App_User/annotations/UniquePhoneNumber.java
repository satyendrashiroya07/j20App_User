package shiroya.j20App_User.annotations;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import shiroya.j20App_User.validatorClasses.UniquePhoneNumberValidator;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = UniquePhoneNumberValidator.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface UniquePhoneNumber {

    String message() default "Phone number already exists";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}