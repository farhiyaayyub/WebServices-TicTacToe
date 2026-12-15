package com.svi.validation;

import com.svi.util.DateUtils;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

public class ValidDateTimeValidator implements ConstraintValidator<ValidDateTime, String> {
    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        return value == null || DateUtils.tryParse(value) != null;
    }
}
