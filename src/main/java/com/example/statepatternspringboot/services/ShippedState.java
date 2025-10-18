package com.example.statepatternspringboot.services;

import com.example.statepatternspringboot.entity.Order;
import com.example.statepatternspringboot.entity.OrderStatus;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class ShippedState implements OrderState {
    @Override
    public void ship(Order order) {
        log.warn("Order {} already SHIPPED", order.getId());
        throw new IllegalStateException("Order already SHIPPED");
    }

    @Override
    public void cancel(Order order) {
        order.setStatus(OrderStatus.CANCELLED);
        log.info("Order {} CANCELLED", order.getId());
    }

    @Override
    public void deliver(Order order) {
        order.setStatus(OrderStatus.DELIVERED);
        log.info("Order {} DELIVERED", order.getId());
    }

    @Override
    public OrderStatus getStatus() {
        return OrderStatus.SHIPPED;
    }
}
