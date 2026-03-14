package com.microservice.orders.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class AuthClient {
    @Autowired
    private RestTemplate restTemplate;

    public boolean validateToken(String token)
    {
        String url="http://AUTH-SERVICE/auth/validate?token=" + token;
        return restTemplate.getForObject(url,Boolean.class);
    }
    public String extractRole(String token)
    {
        String url="http://AUTH-SERVICE/auth/extractrole?token=" + token;
        return restTemplate.getForObject(url,String.class);
    }

}
