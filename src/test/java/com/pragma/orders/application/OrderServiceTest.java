package com.pragma.orders.application;

import com.pragma.orders.domain.Order;
import com.pragma.orders.infrastructure.OrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

@SpringBootTest
class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @InjectMocks
    private OrderService orderService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCreateOrder() {
        Order order = new Order();
        order.setCustomerName("John Doe");
        order.setProductName("Product 1");
        order.setQuantity(10);

        when(orderRepository.save(order)).thenReturn(order);

        Order createdOrder = orderService.createOrder(order);

        assertNotNull(createdOrder);
        assertEquals("John Doe", createdOrder.getCustomerName());
    }

    @Test
    void testGetAllOrders() {
        Order order1 = new Order();
        order1.setCustomerName("John Doe");
        order1.setProductName("Product 1");
        order1.setQuantity(10);

        Order order2 = new Order();
        order2.setCustomerName("Jane Doe");
        order2.setProductName("Product 2");
        order2.setQuantity(20);

        when(orderRepository.findAll()).thenReturn(Arrays.asList(order1, order2));

        List<Order> orders = orderService.getAllOrders();

        assertEquals(2, orders.size());
        assertEquals("John Doe", orders.get(0).getCustomerName());
        assertEquals("Jane Doe", orders.get(1).getCustomerName());
    }

    @Test
    void testGetOrderById() {
        Order order = new Order();
        order.setId(1L);
        order.setCustomerName("John Doe");
        order.setProductName("Product 1");
        order.setQuantity(10);

        when(orderRepository.findById(1L)).thenReturn(Optional.of(order));

        Order foundOrder = orderService.getOrderById(1L);

        assertNotNull(foundOrder);
        assertEquals(1L, foundOrder.getId());
        assertEquals("John Doe", foundOrder.getCustomerName());
    }
}