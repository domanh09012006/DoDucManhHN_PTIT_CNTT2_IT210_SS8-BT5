package org.example.bt5.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.example.bt5.annotation.ValidDateRange;
import org.example.bt5.dto.TourDto;

public class ValidDateRangeValidator implements ConstraintValidator<ValidDateRange, TourDto> {

    @Override
    public boolean isValid(TourDto dto, ConstraintValidatorContext context) {
        if (dto.getStartDate() == null || dto.getEndDate() == null) {
            return true;
        }
        return dto.getEndDate().isAfter(dto.getStartDate());
    }
}