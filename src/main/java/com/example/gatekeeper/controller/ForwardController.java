package com.example.gatekeeper.controller;

import com.example.gatekeeper.models.ApiKey;
import com.example.gatekeeper.models.Plans;
import com.example.gatekeeper.service.ApiKeyService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/forward")
public class ForwardController {
    private final ApiKeyService apiKeyService;
    public ForwardController(ApiKeyService apiKeyService){
            this.apiKeyService=apiKeyService;
    }
    @PostMapping
    public String createApi(@RequestBody ApiKey apiKey){
       return apiKeyService.createApi(apiKey);
    }
    @GetMapping
    public ApiKey  hit(@RequestHeader("x-api-key") String apiKey){
        return apiKeyService.getPlan(apiKey);
    }
}

