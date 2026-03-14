package com.microservice.orders.controller;

import com.microservice.orders.dto.RequestDto;
import com.microservice.orders.dto.ResponseDto;
import com.microservice.orders.service.OrderService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping("/order/traders")
@PreAuthorize("hasRole('TRADER')")
public class TraderController {

    private final OrderService orderService;
    public TraderController(OrderService orderService)
    {
        this.orderService=orderService;
    }
    @GetMapping("all")
    public Collection<ResponseDto> getAll(){
       return orderService.getAll();
    }
    @GetMapping("{id}")
    public ResponseDto getById(@PathVariable Long id)
    {
        return orderService.getById(id);
    }
    @PostMapping("add")
    public String addOrder(@RequestBody RequestDto requestDto)
    {
        return orderService.createOrder(requestDto);
    }
}
