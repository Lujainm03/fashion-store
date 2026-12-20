package com.fashion;

import com.fashion.model.Order;
import com.fashion.service.*;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class OrderServiceTest {
    private UserService userService;
    private OrderService orderService;

    @BeforeEach
    void setUp() {
        userService = new UserService();
        orderService = new OrderService(userService);
        userService.register("Alice", "alice@uni.edu", "Secure@123");
        userService.addBalance("alice@uni.edu", 500.0);
    }

    @Test
    void testCheckoutValid() {
        Order order = orderService.checkout("alice@uni.edu", 160.0);
        assertEquals("PAID", order.getStatus());
        assertEquals(340.0, userService.getUser("alice@uni.edu").getBalance());
    }

    @Test
    void testCheckoutInsufficientBalance() {
        assertThrows(IllegalArgumentException.class,
            () -> orderService.checkout("alice@uni.edu", 1000.0));
    }

    @Test
    void testCancelOrder() {
        Order order = orderService.checkout("alice@uni.edu", 160.0);
        orderService.cancelOrder(order);
        assertEquals("CANCELLED", order.getStatus());
        assertEquals(500.0, userService.getUser("alice@uni.edu").getBalance());
    }
}