package com.example.statepatternspringboot.services;

import com.example.statepatternspringboot.entity.Order;
import com.example.statepatternspringboot.entity.OrderStatus;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class CancelledSate implements OrderState {
    @Override
    public void ship(Order order) {
        log.warn("Order {} CANCELLED", order.getId());
        throw new IllegalStateException("Order already cancelled");
    }

    @Override
    public void cancel(Order order) {
        log.warn("Order {} CANCELLED", order.getId());
        throw new IllegalStateException("Order already cancelled");
    }

    @Override
    public void deliver(Order order) {
        log.warn("Order {} CANCELLED", order.getId());
        throw new IllegalStateException("Order already cancelled");
    }

    @Override
    public OrderStatus getStatus() {
        return OrderStatus.CANCELLED;
    }
}
