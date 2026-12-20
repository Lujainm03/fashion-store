package com.fashion;

import com.fashion.model.Product;
import com.fashion.service.ProductService;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class ProductServiceTest {
    private ProductService productService;

    @BeforeEach
    void setUp() {
        productService = new ProductService();
    }

    @Test
    void testAddProductValid() {
        Product p = productService.addProduct("Jeans", 50.0, 10, "Clothing");
        assertEquals("Jeans", p.getName());
    }

    @Test
    void testAddProductEmptyName() {
        assertThrows(IllegalArgumentException.class,
            () -> productService.addProduct("", 50.0, 10, "Clothing"));
    }

    @Test
    void testAddProductNegativePrice() {
        assertThrows(IllegalArgumentException.class,
            () -> productService.addProduct("Jeans", -10.0, 10, "Clothing"));
    }

    @Test
    void testAddProductNegativeStock() {
        assertThrows(IllegalArgumentException.class,
            () -> productService.addProduct("Jeans", 50.0, -1, "Clothing"));
    }

    @Test
    void testAddDuplicateProduct() {
        productService.addProduct("Jeans", 50.0, 10, "Clothing");
        assertThrows(IllegalArgumentException.class,
            () -> productService.addProduct("Jeans", 60.0, 5, "Clothing"));
    }

    @Test
    void testDeleteProduct() {
        productService.addProduct("Jeans", 50.0, 10, "Clothing");
        productService.deleteProduct("Jeans");
        assertNull(productService.getProduct("Jeans"));
    }

    @Test
    void testDeleteNonExistent() {
        assertThrows(IllegalArgumentException.class,
            () -> productService.deleteProduct("Ghost"));
    }

    @Test
    void testSearchByName() {
        productService.addProduct("Blue Jeans", 50.0, 10, "Clothing");
        productService.addProduct("Red Shirt", 30.0, 5, "Clothing");
        assertEquals(1, productService.searchByName("jeans").size());
    }
}