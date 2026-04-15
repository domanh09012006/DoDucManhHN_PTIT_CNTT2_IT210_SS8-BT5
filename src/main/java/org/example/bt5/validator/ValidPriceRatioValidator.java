package org.example.bt5.validator;

import org.example.bt5.annotation.ValidPriceRatio;
import org.example.bt5.dto.TourDto;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class ValidPriceRatioValidator implements ConstraintValidator<ValidPriceRatio, TourDto> {

    @Override
    public boolean isValid(TourDto dto, ConstraintValidatorContext context) {
        if (dto.getAdultPrice() == null || dto.getChildPrice() == null) {
            return true;
        }
        return dto.getChildPrice() <= dto.getAdultPrice();
    }
}