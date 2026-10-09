package net.vinograd.technicalserviceapi.request.dto.filter.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import net.vinograd.technicalserviceapi.request.dto.filter.DateRange;

public class DataRangeValidator implements ConstraintValidator<ValidDataRange, DateRange> {

    @Override
    public void initialize(ValidDataRange constraintAnnotation) {
        ConstraintValidator.super.initialize(constraintAnnotation);
    }

    @Override
    public boolean isValid(DateRange value, ConstraintValidatorContext context) {
        return value.from().isBefore(value.to());
    }

}