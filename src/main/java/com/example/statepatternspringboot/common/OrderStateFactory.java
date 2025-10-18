package com.example.statepatternspringboot.common;

import com.example.statepatternspringboot.entity.OrderStatus;
import com.example.statepatternspringboot.services.OrderState;
import org.springframework.stereotype.Component;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

@Component
public class OrderStateFactory {
    private final Map<OrderStatus, OrderState> stateMap = new EnumMap<>(OrderStatus.class);

    public OrderStateFactory(List<OrderState> states) {
        for (OrderState state : states) {
            stateMap.put(state.getStatus(), state);
        }
    }

    public OrderState getState(OrderStatus order) {
        OrderState state = stateMap.get(order);

        if (state == null) {
            throw new IllegalStateException("State not found");
        }

        return state;
    }
}
