package com.example.statepatternspringboot.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "`orders`")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Getter private UUID id;

    @Column
    @Getter @Setter private UUID owner;

    @Column
    @Getter @Setter private String comments;

    @Column
    @Enumerated(EnumType.STRING)
    @Getter @Setter private OrderStatus status = OrderStatus.PENDING;
}
