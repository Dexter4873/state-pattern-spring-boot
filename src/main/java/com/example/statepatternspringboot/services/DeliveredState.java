package com.example.statepatternspringboot.services;

import com.example.statepatternspringboot.entity.Order;
import com.example.statepatternspringboot.entity.OrderStatus;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class DeliveredState implements OrderState{
    @Override
    public void ship(Order order) {
        log.warn("Order {} already DELIVERED", order.getId());
        throw new IllegalStateException("Order already delivered");
    }

    @Override
    public void cancel(Order order) {
        log.warn("Order {} DELIVERED", order.getId());
        throw new IllegalStateException("Order already delivered");
    }

    @Override
    public void deliver(Order order) {
        log.warn("Order {} DELIVERED", order.getId());
        throw new IllegalStateException("Order already delivered");
    }

    @Override
    public OrderStatus getStatus() {
        return OrderStatus.DELIVERED;
    }
}
