package com.platform.usermanagement.service;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import com.platform.usermanagement.model.Alumni;
import com.platform.usermanagement.model.Role;
import com.platform.usermanagement.model.Student;
import com.platform.usermanagement.model.User;
import com.platform.usermanagement.repository.UserRepository;

class UserServiceTest {

    private UserRepository userRepository;
    private UserService userService;

    @BeforeEach
    void setup() {
        userRepository = mock(UserRepository.class);
        userService = new UserService(userRepository);
    }

    @Test
    void alumniRegistration_Success() {

        Alumni alumni = new Alumni();
        alumni.setName("Rahul");
        alumni.setEmail("rahul@gmail.com");
        alumni.setPassword("password123");

        when(userRepository.findByEmail("rahul@gmail.com"))
                .thenReturn(Optional.empty());

        when(userRepository.save(alumni))
                .thenReturn(alumni);

        User saved = userService.register(alumni);

        assertNotNull(saved);
        assertEquals(Role.ALUMNI, saved.getRole());
    }

    @Test
    void studentRegistration_InvalidEmail() {

        Student student = new Student();
        student.setEmail("invalid-email");
        student.setPassword("password123");

        assertThrows(RuntimeException.class,
                () -> userService.register(student));
    }

    @Test
    void registration_DuplicateEmail() {

        Alumni alumni = new Alumni();
        alumni.setEmail("rahul@gmail.com");
        alumni.setPassword("password123");

        when(userRepository.findByEmail("rahul@gmail.com"))
                .thenReturn(Optional.of(new Alumni()));

        assertThrows(RuntimeException.class,
                () -> userService.register(alumni));
    }

    @Test
    void login_Success() {

        Alumni alumni = new Alumni();
        alumni.setEmail("rahul@gmail.com");
        alumni.setPassword("password123");

        when(userRepository.findByEmail("rahul@gmail.com"))
                .thenReturn(Optional.of(alumni));

        String result = userService.login("rahul@gmail.com", "password123");

        assertTrue(result.contains("Login successful"));
    }

    @Test
    void login_WrongPassword() {

        Alumni alumni = new Alumni();
        alumni.setEmail("rahul@gmail.com");
        alumni.setPassword("password123");

        when(userRepository.findByEmail("rahul@gmail.com"))
                .thenReturn(Optional.of(alumni));

        assertThrows(RuntimeException.class,
                () -> userService.login("rahul@gmail.com", "wrongpass"));
    }
}