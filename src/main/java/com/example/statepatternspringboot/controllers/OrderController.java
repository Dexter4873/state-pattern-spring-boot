package com.example.statepatternspringboot.controllers;

import com.example.statepatternspringboot.common.OkResponse;
import com.example.statepatternspringboot.dto.CreateOrderDto;
import com.example.statepatternspringboot.dto.OrderDto;
import com.example.statepatternspringboot.services.OrderService;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

import static com.example.statepatternspringboot.common.OkResponse.DEFAULT_RESPONSE;

@RestController
@RequestMapping("/orders")
@AllArgsConstructor
public class OrderController {
    private final OrderService orderService;
    private final ModelMapper modelMapper;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OrderDto create(@RequestBody CreateOrderDto createOrderDto) {
        return modelMapper.map(orderService.create(createOrderDto), OrderDto.class);
    }

    @PostMapping("/cancelled/{id}")
    public OkResponse cancelled(@PathVariable String id) {
       return OkResponse.DEFAULT_RESPONSE;
    }
}
