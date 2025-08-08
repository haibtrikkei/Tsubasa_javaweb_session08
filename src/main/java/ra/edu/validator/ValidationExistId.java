package ra.edu.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class ValidationExistId implements ConstraintValidator<ValidateExistId, String> {
    @Override
    public void initialize(ValidateExistId constraintAnnotation) {
        ConstraintValidator.super.initialize(constraintAnnotation);
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        boolean bl = true; // gia lap goi ham cua repo de check id da trung chua
        if(bl){
            return false;
        }else
            return true;
    }
}
