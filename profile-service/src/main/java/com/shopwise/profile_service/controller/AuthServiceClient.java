package com.shopwise.profile_service.controller;

import com.shopwise.profile_service.dto.AuthRequestDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "auth-service", url = "http://localhost:8081")
public interface AuthServiceClient {

    @PostMapping("/auth/login")
    String login(@RequestBody AuthRequestDto authRequestDto);
}
