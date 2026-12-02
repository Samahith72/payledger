package com.samahith.payledger.service;

import org.springframework.boot.webmvc.autoconfigure.WebMvcProperties.Apiversion.Use;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.samahith.payledger.domain.User;
import com.samahith.payledger.dto.RegisterRequest;
import com.samahith.payledger.dto.RegisterResponse;
import com.samahith.payledger.repository.UserRepository;

import jakarta.transaction.Transactional;

@Service 
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }


    @Transactional 
    public RegisterResponse register(RegisterRequest request){

        //checking if the user already exists
        if(userRepository.existsByEmail(request.getEmail())){
            throw new IllegalArgumentException("Email already registered");
        }

        //create a new user
        User user = new User();

        user.setEmail(request.getEmail());
        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));

        User savedUser = userRepository.save(user);

        //Return the safe response
        return  new RegisterResponse(
            savedUser.getId(),
            savedUser.getEmail() ,
            savedUser.getRole(),
            savedUser.getCreatedAt());
    }
    

}
