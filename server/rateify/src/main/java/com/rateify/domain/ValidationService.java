package com.rateify.domain;

//import javax.validation.ConstraintViolation;
//import javax.validation.Validation;
//import javax.validation.Validator;
//import javax.validation.ValidatorFactory;
import java.util.Set;
import jakarta.validation.*;

public class ValidationService<T> {
    public void validate(T object, Result<T> result) {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        Validator validator = factory.getValidator();

        Set<ConstraintViolation<T>> violations = validator.validate(object);

        if (!violations.isEmpty()) {
            for (ConstraintViolation<T> violation : violations) {
                result.addMessage(violation.getMessage(), ResultType.INVALID);
            }
        }
    }
}
