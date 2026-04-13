package com.example.gatekeeper.models;

import jakarta.persistence.*;

@Entity
public class ApiKey {
    @Id
    private String apiKey;
    @Enumerated(EnumType.STRING)
    private Status status;
    @ManyToOne@JoinColumn(name = "user_id")
    private Users user;

    public String getApiKey() {
        return apiKey;
    }

    public void setApiKey(String apiKey) {
        this.apiKey = apiKey;
    }

}
