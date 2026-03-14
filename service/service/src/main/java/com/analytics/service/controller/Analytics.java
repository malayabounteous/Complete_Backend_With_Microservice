package com.analytics.service.controller;

import com.analytics.service.model.Analytic;
import com.analytics.service.model.Order;
import com.analytics.service.service.AnalyticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;

@RestController
@RequestMapping("/analytics")
public class Analytics {

    private  AnalyticsService analyticsService;
    public Analytics(AnalyticsService analyticsService)
    {
        this.analyticsService=analyticsService;
    }
    @GetMapping("/all")
    public Analytic getAnalytics(@RequestHeader("Authorization") String token)
    {
        token=token.substring(7);
        return  analyticsService.analytics(token);
    }
    @GetMapping("/orders")
    public Collection<Order> getAll(@RequestHeader("Authorization")String token)
    {
        token=token.substring(7);
        return analyticsService.allOrder(token);
    }

}
