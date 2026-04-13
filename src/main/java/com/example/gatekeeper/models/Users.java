package com.example.gatekeeper.models;

import jakarta.persistence.*;

@Entity
public class Users {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long user_id;
    private String name;
    @Enumerated(EnumType.STRING)
    private Plans plan;
}
