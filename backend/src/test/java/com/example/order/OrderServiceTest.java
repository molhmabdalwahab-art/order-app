package com.example.order;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private PaymentGateway gateway;

    private OrderService service;

    @BeforeEach
    void setUp() {
        service = new OrderService(gateway);
    }

    @Test
    void successfulCheckoutReturnsPaidAndCorrectTotal() {
        when(gateway.charge("C-101", 108.0)).thenReturn(true);

        Order order = service.checkout("C-101", 2, 60.0);

        assertEquals("PAID", order.getStatus());
        assertEquals(108.0, order.getTotal(), 0.001);
        verify(gateway).charge("C-101", 108.0);
    }

    @Test
    void declinedPaymentReturnsFailed() {
        when(gateway.charge("C-102", 40.0)).thenReturn(false);

        Order order = service.checkout("C-102", 2, 20.0);

        assertEquals("FAILED", order.getStatus());
        assertEquals(40.0, order.getTotal(), 0.001);
        verify(gateway).charge("C-102", 40.0);
    }

    @Test
    void missingCustomerIdIsRejectedWithoutCallingGateway() {
        assertThrows(IllegalArgumentException.class,
                () -> service.checkout(" ", 1, 20.0));
        verifyNoInteractions(gateway);
    }

    @Test
    void zeroQuantityIsRejectedWithoutCallingGateway() {
        assertThrows(IllegalArgumentException.class,
                () -> service.checkout("C-103", 0, 20.0));
        verifyNoInteractions(gateway);
    }

    @Test
    void negativeQuantityIsRejectedWithoutCallingGateway() {
        assertThrows(IllegalArgumentException.class,
                () -> service.checkout("C-104", -2, 20.0));
        verifyNoInteractions(gateway);
    }

    @Test
    void zeroUnitPriceIsRejectedWithoutCallingGateway() {
        assertThrows(IllegalArgumentException.class,
                () -> service.checkout("C-105", 2, 0.0));
        verifyNoInteractions(gateway);
    }

    @Test
    void negativeUnitPriceIsRejectedWithoutCallingGateway() {
        assertThrows(IllegalArgumentException.class,
                () -> service.checkout("C-106", 2, -5.0));
        verifyNoInteractions(gateway);
    }

    @Test
    void subtotalExactly100HasNoDiscount() {
        when(gateway.charge("C-107", 100.0)).thenReturn(true);

        Order order = service.checkout("C-107", 2, 50.0);

        assertEquals(100.0, order.getTotal(), 0.001);
        verify(gateway).charge("C-107", 100.0);
    }


@Test
void subtotalAbove100GetsTenPercentDiscount() {
    when(gateway.charge("C-108", 91.8)).thenReturn(true);

    Order order = service.checkout("C-108", 2, 51);

    assertEquals(91.8, order.getTotal(), 0.0001);
    verify(gateway).charge("C-108", 91.8);
}

}
