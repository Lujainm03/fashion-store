package com.fashion;

import com.fashion.model.User;
import com.fashion.service.UserService;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

public class UserServiceTest {
    private UserService userService;

    @BeforeEach
    void setUp() {
        userService = new UserService();
    }

    @Test
    void testRegisterValid() {
        User user = userService.register("Alice", "alice@uni.edu", "Secure@123");
        assertEquals("CUSTOMER", user.getRole());
        assertEquals("alice@uni.edu", user.getEmail());
    }

    @Test
    void testRegisterEmptyName() {
        assertThrows(IllegalArgumentException.class,
            () -> userService.register("", "alice@uni.edu", "Secure@123"));
    }

    @Test
    void testRegisterInvalidEmail() {
        assertThrows(IllegalArgumentException.class,
            () -> userService.register("Alice", "bad-email", "Secure@123"));
    }

    @Test
    void testRegisterShortPassword() {
        assertThrows(IllegalArgumentException.class,
            () -> userService.register("Alice", "alice@uni.edu", "123"));
    }

    @Test
    void testRegisterDuplicateEmail() {
        userService.register("Alice", "alice@uni.edu", "Secure@123");
        assertThrows(IllegalArgumentException.class,
            () -> userService.register("Bob", "alice@uni.edu", "Secure@123"));
    }

    @Test
    void testLoginValid() {
        userService.register("Alice", "alice@uni.edu", "Secure@123");
        User user = userService.login("alice@uni.edu", "Secure@123");
        assertEquals("Alice", user.getName());
    }

    @Test
    void testLoginUserNotFound() {
        assertThrows(IllegalArgumentException.class,
            () -> userService.login("nobody@uni.edu", "Secure@123"));
    }

    @Test
    void testLoginWrongPassword() {
        userService.register("Alice", "alice@uni.edu", "Secure@123");
        assertThrows(IllegalArgumentException.class,
            () -> userService.login("alice@uni.edu", "WrongPass"));
    }

    @Test
    void testAddBalanceValid() {
        userService.register("Alice", "alice@uni.edu", "Secure@123");
        userService.addBalance("alice@uni.edu", 100.0);
        assertEquals(100.0, userService.getUser("alice@uni.edu").getBalance());
    }

    @Test
    void testAddBalanceNegative() {
        userService.register("Alice", "alice@uni.edu", "Secure@123");
        assertThrows(IllegalArgumentException.class,
            () -> userService.addBalance("alice@uni.edu", -50.0));
    }

    @ParameterizedTest
    @CsvSource({
        "Alice, alice@uni.edu, Secure@123, true",
        "Alice, bad-email, Secure@123, false",
        "Alice, alice@uni.edu, 123, false"
    })
    void testRegisterParameterized(String name, String email, String pass, boolean ok) {
        if (ok) {
            assertDoesNotThrow(() -> userService.register(name, email, pass));
        } else {
            assertThrows(IllegalArgumentException.class,
                () -> userService.register(name, email, pass));
        }
    }
}