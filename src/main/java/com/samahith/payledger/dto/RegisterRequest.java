package com.samahith.payledger.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class RegisterRequest {

    @NotBlank 
    @Email 
    private String email;

    @NotBlank 
    @Size(min = 8, max = 20)
    private String password;

    public RegisterRequest(@NotBlank @Email String email, @NotBlank @Size(min = 8, max = 20) String password) {
        this.email = email;
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }
    
}
