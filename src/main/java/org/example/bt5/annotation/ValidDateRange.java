package org.example.bt5.annotation;

import org.example.bt5.validator.ValidDateRangeValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = { ValidDateRangeValidator.class })
@Target({ ElementType.TYPE })
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidDateRange {
    String message() default "Ngay ket thuc phai sau ngay khoi hanh";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}