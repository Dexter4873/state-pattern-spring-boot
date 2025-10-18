package com.example.statepatternspringboot.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class CreateOrderDto {
    @NotNull
    private UUID owner;

    private String comments;
}
