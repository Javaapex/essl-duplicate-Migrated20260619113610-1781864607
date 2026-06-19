package com.example.project.service;

import com.example.project.model.User;
import com.example.project.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @BeforeEach
    void setup() {
        userService = new UserService(userRepository);
    }

    @Test
    void testGetUsers() {
        // Arrange
        List<User> users = List.of(new User(), new User());
        when(userRepository.findAll()).thenReturn(users);

        // Act
        List<User> result = userService.getUsers();

        // Assert
        assertThat(result).isEqualTo(users);
    }

    @Test
    void testGetUsers_EmptyList() {
        // Arrange
        when(userRepository.findAll()).thenReturn(List.of());

        // Act
        List<User> result = userService.getUsers();

        // Assert
        assertThat(result).isEmpty();
    }

    @Test
    void testGetUser_ExistingUser() {
        // Arrange
        User user = new User();
        user.setEmail("test@example.com");
        user.setPassword("password");
        when(userRepository.findUserByEmail("test@example.com")).thenReturn(Optional.of(user));

        // Act
        User result = userService.getUser("test@example.com", "password");

        // Assert
        assertThat(result).isEqualTo(user);
    }

    @Test
    void testGetUser_ExistingUser_InvalidPassword() {
        // Arrange
        User user = new User();
        user.setEmail("test@example.com");
        user.setPassword("password");
        when(userRepository.findUserByEmail("test@example.com")).thenReturn(Optional.of(user));

        // Act and Assert
        assertThatThrownBy(() -> userService.getUser("test@example.com", "wrong_password"))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("password is not correct for email: test@example.com");
    }

    @Test
    void testGetUser_NonExistingUser() {
        // Arrange
        when(userRepository.findUserByEmail("non_existing@example.com")).thenReturn(Optional.empty());

        // Act and Assert
        assertThatThrownBy(() -> userService.getUser("non_existing@example.com", "password"))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("email: non_existing@example.com is not present");
    }

    @Test
    void testGetUserByEmail_ExistingUser() {
        // Arrange
        User user = new User();
        user.setEmail("test@example.com");
        when(userRepository.findUserByEmail("test@example.com")).thenReturn(Optional.of(user));

        // Act
        User result = userService.getUserByEmail("test@example.com");

        // Assert
        assertThat(result).isEqualTo(user);
    }

    @Test
    void testGetUserByEmail_NonExistingUser() {
        // Arrange
        when(userRepository.findUserByEmail("non_existing@example.com")).thenReturn(Optional.empty());

        // Act and Assert
        assertThatThrownBy(() -> userService.getUserByEmail("non_existing@example.com"))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("user with email: non_existing@example.com doesn't exist");
    }

    @Test
    void testAddNewUser_ExistingEmail() {
        // Arrange
        User user = new User();
        user.setEmail("existing@example.com");
        when(userRepository.findUserByEmail("existing@example.com")).thenReturn(Optional.of(user));

        // Act and Assert
        assertThatThrownBy(() -> userService.addNewUser(user))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("email already taken");
    }

    @Test
    void testAddNewUser_NewEmail() {
        // Arrange
        User user = new User();
        user.setEmail("new@example.com");
        when(userRepository.findUserByEmail("new@example.com")).thenReturn(Optional.empty());
        when(userRepository.save(any(User.class))).thenReturn(user);

        // Act
        userService.addNewUser(user);

        // Assert
        verify(userRepository).save(user);
    }

    @Test
    void testUpdateUser_NonExistingUser() {
        // Arrange
        User user = new User();
        user.setEmail("non_existing@example.com");
        when(userRepository.findUserByEmail("non_existing@example.com")).thenReturn(Optional.empty());

        // Act and Assert
        assertThatThrownBy(() -> userService.updateUser("non_existing@example.com", user))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("user with email: non_existing@example.com doesn't exist");
    }

    @Test
    void testUpdateUser_ExistingUser() {
        // Arrange
        User user = new User();
        user.setEmail("existing@example.com");
        User existing = new User();
        existing.setEmail("existing@example.com");
        when(userRepository.findUserByEmail("existing@example.com")).thenReturn(Optional.of(existing));
        when(userRepository.save(any(User.class))).thenReturn(existing);

        // Act
        userService.updateUser("existing@example.com", user);

        // Assert
        verify(userRepository).save(existing);
    }

    @Test
    void testDeleteUserByEmail_NonExistingUser() {
        // Arrange
        when(userRepository.findUserByEmail("non_existing@example.com")).thenReturn(Optional.empty());

        // Act and Assert
        assertThatThrownBy(() -> userService.deleteUserByEmail("non_existing@example.com"))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("user with email: non_existing@example.com doesn't exist");
    }

    @Test
    void testDeleteUserByEmail_ExistingUser() {
        // Arrange
        User user = new User();
        user.setEmail("existing@example.com");
        when(userRepository.findUserByEmail("existing@example.com")).thenReturn(Optional.of(user));

        // Act
        userService.deleteUserByEmail("existing@example.com");

        // Assert
        verify(userRepository).deleteById(user.getId());
    }
}