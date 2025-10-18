package com.example.statepatternspringboot.services;

import com.example.statepatternspringboot.dto.CreateOrderDto;
import com.example.statepatternspringboot.entity.Order;

import java.util.UUID;

public interface OrderService {
    Order create(CreateOrderDto createOrderDto);
    void cancel(UUID id);
}
