package com.samahith.payledger.dto;

import jakarta.validation.Validator;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Set;

@SpringBootTest 
public class RegisterRequestTest {
    
    private final Validator validator = Validation.buildDefaultValidatorFactory().getValidator();

    @Test 
    void shouldRejectInvalidEmail(){
        RegisterRequest request = new RegisterRequest("invalid", "Password123");

        Set<ConstraintViolation<RegisterRequest>> violations = validator.validate(request);

        assertFalse(violations.isEmpty());
    }

    @Test 
    void shouldRejectInvalidPassword(){
        RegisterRequest request = new RegisterRequest("abc@gmail.com", "sasasa");

        Set<ConstraintViolation<RegisterRequest>> violations = validator.validate(request);

        assertFalse(violations.isEmpty());
    }


    @Test 
    void shouldAcceptTheRegistration(){
        RegisterRequest request = new RegisterRequest("abc@gmail.com", "Password123");

        Set<ConstraintViolation<RegisterRequest>> violations = validator.validate(request);

        assertTrue(violations.isEmpty());
    }
}
