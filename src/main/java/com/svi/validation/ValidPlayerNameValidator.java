package com.svi.validation;

import com.svi.constant.AppConstants;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
import java.util.regex.Pattern;

public class ValidPlayerNameValidator implements ConstraintValidator<ValidPlayerName, String> {
    private static final Pattern FORBIDDEN =
            Pattern.compile(AppConstants.PLAYER_NAME_FORBIDDEN_REGEX, Pattern.DOTALL);

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null) {
            return true;
        }
        String trimmed = value.trim();
        return !trimmed.isEmpty()
                && trimmed.length() <= AppConstants.PLAYER_NAME_MAX_LENGTH
                && !FORBIDDEN.matcher(value).matches();
    }
}
