
package com.samahith.payledger.service;

import java.time.Instant;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.security.crypto.password.PasswordEncoder;

import com.samahith.payledger.domain.User;
import com.samahith.payledger.dto.RegisterRequest;
import com.samahith.payledger.dto.RegisterResponse;
import com.samahith.payledger.repository.UserRepository;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private AuthService authService;


    // TEST 1: Successful registration

    @Test
    void shouldRegisterUserSuccessfully() {

        RegisterRequest request =
                new RegisterRequest("abc@gmail.com", "password123");

        User savedUser = new User();
        savedUser.setEmail("abc@gmail.com");
        savedUser.setPasswordHash("encodedPassword");

        when(userRepository.existsByEmail("abc@gmail.com"))
                .thenReturn(false);

        when(passwordEncoder.encode("password123"))
                .thenReturn("encodedPassword");

        when(userRepository.save(any(User.class)))
                .thenAnswer(invocation -> {
                    User user = invocation.getArgument(0);
                    user.setId(1L);
                    return user;
                });

        RegisterResponse response = authService.register(request);

        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals("abc@gmail.com", response.getEmail());
        assertEquals("USER", response.getRole());

        verify(userRepository).existsByEmail("abc@gmail.com");
        verify(passwordEncoder).encode("password123");
        verify(userRepository).save(any(User.class));
    }


    // TEST 2: Password should be hashed

    @Test
    void shouldHashPasswordBeforeSavingUser() {

        RegisterRequest request =
                new RegisterRequest("abc@gmail.com", "password123");

        when(userRepository.existsByEmail("abc@gmail.com"))
                .thenReturn(false);

        when(passwordEncoder.encode("password123"))
                .thenReturn("encodedPassword");

        when(userRepository.save(any(User.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        authService.register(request);

        verify(passwordEncoder).encode("password123");

        verify(userRepository).save(argThat(user ->
                user.getPasswordHash().equals("encodedPassword")
        ));
    }


    // TEST 3: Duplicate email should be rejected

    @Test
    void shouldRejectDuplicateEmail() {

        RegisterRequest request =
                new RegisterRequest("abc@gmail.com", "password123");

        when(userRepository.existsByEmail("abc@gmail.com"))
                .thenReturn(true);

        assertThrows(
                IllegalArgumentException.class,
                () -> authService.register(request)
        );

        verify(userRepository).existsByEmail("abc@gmail.com");

        verify(userRepository, never()).save(any(User.class));

        verify(passwordEncoder, never()).encode(anyString());
    }
}
