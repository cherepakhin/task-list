package com.wimdeblauwe.examples.laravelintermediatetasklist.user;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.lang.reflect.Field;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    private UserServiceImpl userService;

    @Mock
    private UserRepository repository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @BeforeEach
    void setUp() {
        userService = new UserServiceImpl(repository, passwordEncoder);
    }

    private void setId(Object obj, int id) throws Exception {
        Field f = obj.getClass().getDeclaredField("id");
        f.setAccessible(true);
        f.set(obj, id);
    }

    @Test
    void createUser_shouldEncodePasswordAndSave() {
        String rawPassword = "pass";
        String encoded = "{bcrypt}$2a$10...";

        when(passwordEncoder.encode(rawPassword)).thenReturn(encoded);
        when(repository.save(any(User.class))).thenAnswer(invocation -> {
            User u = invocation.getArgument(0);
            setId(u, 1);
            return u;
        });

        User result = userService.createUser("Name", "test@example.com", rawPassword);

        assertNotNull(result);
        assertEquals("Name", result.getName());
        assertEquals("test@example.com", result.getEmail());
        verify(passwordEncoder).encode(rawPassword);
        verify(repository).save(any(User.class));
    }

    @Test
    void getUser_shouldReturnUserWhenExists() {
        User user = new User(1, "Name", "test@example.com", "encoded");
        when(repository.findById(1)).thenReturn(Optional.of(user));

        Optional<User> result = userService.getUser(1);

        assertTrue(result.isPresent());
        assertEquals("Name", result.get().getName());
    }

    @Test
    void getUser_shouldReturnEmptyWhenNotFound() {
        when(repository.findById(99)).thenReturn(Optional.empty());

        Optional<User> result = userService.getUser(99);

        assertTrue(result.isEmpty());
    }
}
