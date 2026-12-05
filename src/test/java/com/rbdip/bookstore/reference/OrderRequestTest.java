package com.rbdip.bookstore.reference;

import com.rbdip.bookstore.order.*;
import com.rbdip.bookstore.product.ProductService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

@ExtendWith(MockitoExtension.class)
public class OrderRequestTest {

    @Mock ProductService productService;
    @Mock OrderRepository orderRepository;
    @Mock CustomerRepository customerRepository;
    @Mock OrderItemService orderItemService;

    @InjectMocks
    OrderService orderService;

    @Test
    void validateCustomerFullNameIsBlank() {
        CreateOrderRequest orderRequest1 = new CreateOrderRequest(
                "", "Moscow, Bulaco, 24", "+78000000000", "regular", "SAVE10",  List.of(new CreateOrderRequest.Item(1L, 2),
                new CreateOrderRequest.Item(2L, 1)));

        assertThatThrownBy(() -> orderService.validateRequest(orderRequest1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("customerFullName is required");
    }

    @Test
    void validateCustomerFullNameIsNull() {
        CreateOrderRequest orderRequest1 = new CreateOrderRequest(
                null, "Moscow, Bulaco, 24", "+78000000000", "regular", "SAVE10",  List.of(new CreateOrderRequest.Item(1L, 2),
                new CreateOrderRequest.Item(2L, 1)));

        assertThatThrownBy(() -> orderService.validateRequest(orderRequest1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("customerFullName is required");
    }

    @Test
    void validateCustomerAddressIsBlank() {
        CreateOrderRequest orderRequest1 = new CreateOrderRequest(
                "Ivan Ivanov", "", "+78000000000", "regular", "SAVE10",  List.of(new CreateOrderRequest.Item(1L, 2),
                new CreateOrderRequest.Item(2L, 1)));

        assertThatThrownBy(() -> orderService.validateRequest(orderRequest1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("customerAddress is required");
    }

    @Test
    void validateCustomerAddressIsNull() {
        CreateOrderRequest orderRequest1 = new CreateOrderRequest(
                "Ivan Ivanov", null, "+78000000000", "regular", "SAVE10",  List.of(new CreateOrderRequest.Item(1L, 2),
                new CreateOrderRequest.Item(2L, 1)));

        assertThatThrownBy(() -> orderService.validateRequest(orderRequest1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("customerAddress is required");
    }

}
