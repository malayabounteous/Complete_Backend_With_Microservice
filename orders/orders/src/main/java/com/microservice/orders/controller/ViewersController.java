package com.microservice.orders.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/order/viewers")
public class ViewersController {


    @GetMapping("/view")
    public String getViews()
    {
        return "This is viewer data";
    }

}
