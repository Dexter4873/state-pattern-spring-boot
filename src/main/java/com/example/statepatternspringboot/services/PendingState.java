package com.example.statepatternspringboot.services;

import com.example.statepatternspringboot.entity.Order;
import com.example.statepatternspringboot.entity.OrderStatus;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class PendingState implements OrderState {
    @Override
    public void ship(Order order) {
        order.setStatus(OrderStatus.SHIPPED);
        log.info("Order {} SHIPPED", order.getId());
    }

    @Override
    public void cancel(Order order) {
        order.setStatus(OrderStatus.CANCELLED);
        log.info("Order {} CANCELLED", order.getId());
    }

    @Override
    public void deliver(Order order) {
        log.warn("Order {} could not be delivered because state is PENDING", order.getId());
        throw new IllegalStateException("Could not deliver an order in PENDING state");
    }

    @Override
    public OrderStatus getStatus() {
        return OrderStatus.PENDING;
    }
}
