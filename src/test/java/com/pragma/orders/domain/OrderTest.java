package com.pragma.orders.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class OrderTest {

    private Order order;

    @BeforeEach
    void setUp() {
        order = new Order();
        order.setCustomerName("John Doe");
        order.setProductName("Product 1");
        order.setQuantity(10);
    }

    @Test
    void testGetCustomerName() {
        assertEquals("John Doe", order.getCustomerName());
    }

    @Test
    void testGetProductName() {
        assertEquals("Product 1", order.getProductName());
    }

    @Test
    void testGetQuantity() {
        assertEquals(10, order.getQuantity());
    }
}