package net.vinograd.technicalserviceapi.request.dto.filter.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Constraint(validatedBy = DateRangeValidator.class)
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidDataRange {

    String message() default "Invalid data range";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

}