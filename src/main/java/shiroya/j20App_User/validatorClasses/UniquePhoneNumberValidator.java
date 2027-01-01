package shiroya.j20App_User.validatorClasses;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import shiroya.j20App_User.annotations.UniquePhoneNumber;
import shiroya.j20App_User.repo.UserRepo;

@Component
@RequiredArgsConstructor
public class UniquePhoneNumberValidator
        implements ConstraintValidator<UniquePhoneNumber, String> {

    private final UserRepo userRepo;

    @Override
    public boolean isValid(
            String phoneNumber,
            ConstraintValidatorContext context) {

        if (phoneNumber == null || phoneNumber.isBlank()) {
            return true;
        }

        return !userRepo.existsByPhoneNumber(phoneNumber);
    }
}
