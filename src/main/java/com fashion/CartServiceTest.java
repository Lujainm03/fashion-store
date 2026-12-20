package com.fashion;

import com.fashion.service.*;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class CartServiceTest {
    private ProductService productService;
    private CartService cartService;

    @BeforeEach
    void setUp() {
        productService = new ProductService();
        cartService = new CartService(productService);
        productService.addProduct("Jeans", 50.0, 10, "Clothing");
    }

    @Test
    void testAddToCartValid() {
        cartService.addToCart("Jeans", 2);
        assertEquals(100.0, cartService.getTotal());
    }

    @Test
    void testAddToCartZeroQuantity() {
        assertThrows(IllegalArgumentException.class,
            () -> cartService.addToCart("Jeans", 0));
    }

    @Test
    void testAddToCartInsufficientStock() {
        assertThrows(IllegalArgumentException.class,
            () -> cartService.addToCart("Jeans", 20));
    }

    @Test
    void testAddToCartProductNotFound() {
        assertThrows(IllegalArgumentException.class,
            () -> cartService.addToCart("Ghost", 1));
    }

    @Test
    void testRemoveFromCart() {
        cartService.addToCart("Jeans", 2);
        cartService.removeFromCart("Jeans");
        assertEquals(0.0, cartService.getTotal());
    }
}