package org.example.bt5.annotation;

import org.example.bt5.validator.ValidPriceRatioValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = { ValidPriceRatioValidator.class })
@Target({ ElementType.TYPE })
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidPriceRatio {
    String message() default "Gia tre em phai nho hon hoac bang gia nguoi lon";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}