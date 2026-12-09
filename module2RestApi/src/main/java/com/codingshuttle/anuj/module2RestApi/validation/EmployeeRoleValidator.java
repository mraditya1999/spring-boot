package com.codingshuttle.anuj.module2RestApi.validation;

import com.codingshuttle.anuj.module2RestApi.annotations.EmployeeRoleValidation;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.util.List;

public class EmployeeRoleValidator implements ConstraintValidator<EmployeeRoleValidation,String > {

    @Override
    public boolean isValid(String inputRole, ConstraintValidatorContext context) {
        List<String> roles = List.of("USER","ADMIN");
        return roles.contains(inputRole);
    }
}
