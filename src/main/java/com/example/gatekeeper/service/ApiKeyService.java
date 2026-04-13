package com.example.gatekeeper.service;

import com.example.gatekeeper.models.ApiKey;
import com.example.gatekeeper.models.Plans;
import com.example.gatekeeper.models.Users;
import com.example.gatekeeper.repository.ApiKeyRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApiKeyService {
    private final ApiKeyRepository apiKeyRepository;
    public ApiKeyService(ApiKeyRepository apiKeyRepository){
        this.apiKeyRepository=apiKeyRepository;
    }
    public boolean getValid(String apiKey){

        return apiKeyRepository.existsByApiKey(apiKey);
    }
    public String createApi(ApiKey apiKey){
        apiKeyRepository.save(apiKey);
        return "API SAVED;";
    }
    public List<ApiKey>  getApiList(){
        return apiKeyRepository.findAll();
    }
    public ApiKey  getPlan(String apiKey){
        return apiKeyRepository.findByApiKey(apiKey);
    }
}
