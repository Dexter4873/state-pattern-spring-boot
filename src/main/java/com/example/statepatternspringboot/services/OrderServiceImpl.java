package com.example.statepatternspringboot.services;

import com.example.statepatternspringboot.common.OrderStateFactory;
import com.example.statepatternspringboot.dto.CreateOrderDto;
import com.example.statepatternspringboot.entity.Order;
import com.example.statepatternspringboot.repository.OrderRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@AllArgsConstructor
@Slf4j
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepo;
    private final OrderStateFactory orderStateFactory;
    private final ModelMapper modelMapper;

    @Override
    public Order create(CreateOrderDto createOrderDto) {
        Order order = modelMapper.map(createOrderDto, Order.class);
        order = orderRepo.save(order);
        log.info("Order {} created", order.getId());

        OrderState state = orderStateFactory.getState(order.getStatus());
        state.ship(order);

        return orderRepo.save(order);
    }

    @Override
    public void cancel(UUID id) {
        Order order = orderRepo.findById(id).orElseThrow(() -> new RuntimeException("Order not found"));

        OrderState state = orderStateFactory.getState(order.getStatus());
        state.cancel(order);

        orderRepo.save(order);
    }
}
