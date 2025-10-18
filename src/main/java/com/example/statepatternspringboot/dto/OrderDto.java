package com.example.statepatternspringboot.dto;

import com.example.statepatternspringboot.entity.OrderStatus;
import lombok.Data;

import java.util.UUID;

@Data
public class OrderDto {
    private UUID id;
    private String comments;
    private OrderStatus status;
}
