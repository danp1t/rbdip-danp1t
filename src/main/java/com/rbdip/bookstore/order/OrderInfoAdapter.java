package com.rbdip.bookstore.order;

import com.rbdip.bookstore.review.OrderInfoPort;
import org.springframework.stereotype.Component;

@Component
public class OrderInfoAdapter implements OrderInfoPort {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;

    public OrderInfoAdapter(OrderRepository orderRepository, OrderItemRepository orderItemRepository) {
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
    }

    @Override
    public boolean isEmpty() {
        return orderRepository.findAll().isEmpty();
    }

    @Override
    public boolean isEmptyItems() {
        return orderItemRepository.findAll().isEmpty();
    }
}