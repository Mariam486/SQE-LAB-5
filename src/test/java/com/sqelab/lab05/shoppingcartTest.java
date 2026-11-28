
package com.sqelab.lab05;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class shoppingcartTest {

    private shoppingcart cart;

    // Create a fresh cart before every test
    @BeforeEach
    void setUp() {
        cart = new shoppingcart();
    }

    // REQ-1: Add an item
    @Test
    @DisplayName("Should add an item to the cart")
    void testAddItem() {
        cart.addItem("Pen", 20, 2);

        assertEquals(2, cart.getItemCount());
    }

    // REQ-1: Add same item again
    @Test
    void testDuplicateItem() {
        cart.addItem("Pen", 20, 2);
        cart.addItem("Pen", 20, 3);

        assertEquals(5, cart.getItemCount());
    }

    // REQ-2: Empty name should throw exception
    @Test
    void testEmptyName() {
        assertThrows(IllegalArgumentException.class,
                () -> cart.addItem("", 20, 2));
    }

    // REQ-2: Invalid price should throw exception
    @Test
    void testInvalidPrice() {
        assertThrows(IllegalArgumentException.class,
                () -> cart.addItem("Pen", 0, 2));
    }

    // REQ-2: Invalid quantity should throw exception
    @Test
    void testInvalidQuantity() {
        assertThrows(IllegalArgumentException.class,
                () -> cart.addItem("Pen", 20, 0));
    }

    // REQ-3: Calculate total
    @Test
    void testGetTotal() {
        cart.addItem("Pen", 100, 2);
        cart.addItem("Book", 50, 1);

        assertEquals(250, cart.getTotal());
    }

    // REQ-4: Test valid discount boundaries
    @ParameterizedTest
    @CsvSource({
        "0, 200",
        "50, 100"
    })
    void testValidDiscount(int discount, int expectedTotal) {
        cart.addItem("Book", 100, 2);
        cart.applyDiscount(discount);

        assertEquals(expectedTotal, cart.getTotal());
    }

    // REQ-4: Test invalid discounts
    @ParameterizedTest
    @CsvSource({
        "-1",
        "51"
    })
    void testInvalidDiscount(int discount) {
        assertThrows(IllegalArgumentException.class,
                () -> cart.applyDiscount(discount));
    }

    // REQ-5: Remove existing item
    @Test
    void testRemoveExistingItem() {
        cart.addItem("Pen", 20, 2);

        assertTrue(cart.removeItem("Pen"));
    }

    // REQ-5: Remove nonexistent item
    @Test
    void testRemoveNonexistentItem() {
        assertFalse(cart.removeItem("Book"));
    }

    // REQ-6: Count all item quantities
    @Test
    void testGetItemCount() {
        cart.addItem("Pen", 20, 2);
        cart.addItem("Book", 50, 3);

        assertEquals(5, cart.getItemCount());
    }

    // Test multiple conditions together
    @Test
    void testCartUsingAssertAll() {
        cart.addItem("Pen", 20, 2);
        cart.addItem("Book", 50, 1);

        assertAll(
            () -> assertEquals(90, cart.getTotal()),
            () -> assertEquals(3, cart.getItemCount()),
            () -> assertTrue(cart.removeItem("Pen")),
            () -> assertEquals(1, cart.getItemCount())
        );
    }
}
