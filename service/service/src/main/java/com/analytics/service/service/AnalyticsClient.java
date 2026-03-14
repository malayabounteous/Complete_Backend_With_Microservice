package com.analytics.service.service;

import com.analytics.service.model.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import org.springframework.http.HttpHeaders;
import java.util.Arrays;
import java.util.Collection;

import static org.springframework.http.HttpMethod.GET;


@Service
public class AnalyticsClient {

    @Autowired
    private RestTemplate restTemplate;

    public Collection<Order> getAll(String token)
    {
        System.out.println("inside get all in analytics client");
        String url="http://ORDER-SERVICE/order/admin/orders";
        org.springframework.http.HttpHeaders headers=new HttpHeaders();
        headers.set("Authorization","Bearer "+token);
        HttpEntity<String>httpEntity=new HttpEntity<>(headers);
        ResponseEntity<Order[]>response=restTemplate.exchange(
                url,
                GET,
                httpEntity,
                Order[].class
        );
        return Arrays.asList(response.getBody());
    }
    public boolean validateToken(String token)
    {
        System.out.println("inside validate toekn api of analytics service");
        String url="http://AUTH-SERVICE/auth/validate?token=" + token;
        return restTemplate.getForObject(url,Boolean.class);
    }
    public String extractRole(String token )
    {
        System.out.println("inside extract role of analytics");
        String url="http://AUTH-SERVICE/auth/extractrole?token=" + token;
        return restTemplate.getForObject(url,String.class);
    }
}
