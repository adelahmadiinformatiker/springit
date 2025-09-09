package com.adelahmadi.springit.dto.validation;

import com.adelahmadi.springit.dto.RegisterRequest;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PasswordsMatchValidator implements ConstraintValidator<PasswordsMatch, RegisterRequest> {

    @Override
    public boolean isValid(RegisterRequest dto, ConstraintValidatorContext context) {
        if (dto == null)
            return true;
        String p1 = dto.getPassword();
        String p2 = dto.getConfirmPassword();
        if (p1 == null || p2 == null)
            return false;
        return p1.equals(p2);
    }
}
