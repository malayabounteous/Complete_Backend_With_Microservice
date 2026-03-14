package com.microservice.orders.controller;

import com.microservice.orders.dto.ResponseDto;
import com.microservice.orders.service.OrderService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;

@RestController
@RequestMapping("/order/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private final OrderService orderService;

    public AdminController(OrderService orderService)
    {
        this.orderService=orderService;
    }

    @GetMapping("/orders")
    public Collection<ResponseDto> getAll(){
        return orderService.getAll();
    }



}
