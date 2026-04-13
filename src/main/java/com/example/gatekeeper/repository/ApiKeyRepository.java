package com.example.gatekeeper.repository;

import com.example.gatekeeper.models.ApiKey;
import com.example.gatekeeper.models.Plans;
import com.example.gatekeeper.models.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ApiKeyRepository extends JpaRepository<ApiKey,String> {
    boolean existsByApiKey(String apiKey);

    ApiKey  findByApiKey(String apiKey);
}
