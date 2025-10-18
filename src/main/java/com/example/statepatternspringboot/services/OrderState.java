package com.example.statepatternspringboot.services;

import com.example.statepatternspringboot.entity.Order;
import com.example.statepatternspringboot.entity.OrderStatus;

public interface OrderState {
    void ship(Order order);
    void cancel(Order order);
    void deliver(Order order);
    OrderStatus getStatus();
}
