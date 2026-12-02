package com.samahith.payledger.config;

import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;


@SpringBootTest 
public class PasswordConfigTest {

    @Autowired 
    private PasswordEncoder passwordEncoder;


    //Testing for generating the hashedPassword
    @Test
    void shouldEncodePassword(){
        String rawPassword = "MyPassword123";
        String hashedPassword = passwordEncoder.encode(rawPassword);
        System.out.println(hashedPassword);
        assertNotEquals(rawPassword, hashedPassword);
    }


    //Testing for same password generating two different hash
    @Test 
    void shouldGenerateDifferentHashesFromSamePassword(){
        String rawPassword = "MyPassword123";

        String firstHash = passwordEncoder.encode(rawPassword);
        String secondHash = passwordEncoder.encode(rawPassword);

        assertNotEquals(firstHash,secondHash);
    }

    //Testing for hashed password matching original password
    @Test 
    void shouldMatchRawPasswordWithHashedPassword(){
        String rawPassword = "MyPassword123";

        String hashedPassword = passwordEncoder.encode(rawPassword);
        assertTrue(passwordEncoder.matches(rawPassword, hashedPassword));
    }
}
