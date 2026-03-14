package com.microservice.orders.service;

import com.microservice.orders.dto.RequestDto;
import com.microservice.orders.dto.ResponseDto;
import com.microservice.orders.model.Order;
import com.microservice.orders.repository.OrderRepo;
import org.springframework.stereotype.Service;
import java.util.Collection;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

@Service
public class OrderService {

    private final OrderRepo orderRepo;
    private final int cores=Runtime.getRuntime().availableProcessors();

    private final ThreadPoolExecutor executorService = new ThreadPoolExecutor(2, cores, 3000, TimeUnit.SECONDS, new ArrayBlockingQueue<>(10));

    public OrderService(OrderRepo orderRepo)
    {
        this.orderRepo=orderRepo;
    }
    public String createOrder(RequestDto requestDto) {

        Order order = new Order();
        order.setProduct(requestDto.getProduct());
        order.setQuantity(requestDto.getQuantity());
        order.setPrice(requestDto.getPrice());
        order.setCustomerId(requestDto.getCustomerId());
        order.setOrderStatus("NEW");
        order.setOrderType(requestDto.getOrderType());

        orderRepo.save(order);

        processOrder(order);

        return "Order added Successfully";
    }
    public ResponseDto getById(Long id)
    {
        Order order=orderRepo.findById(id).orElseThrow(()->new RuntimeException("Order not found"));
        ResponseDto responseDto=new ResponseDto();
        responseDto.setId(order.getId());
        responseDto.setProduct(order.getProduct());
        responseDto.setQuantity(order.getQuantity());
        responseDto.setPrice(order.getPrice());
        responseDto.setCustomerId(order.getCustomerId());
        responseDto.setOrderStatus(order.getOrderStatus());
        return responseDto;
    }
    public Collection<ResponseDto> getAll()
    {
        return orderRepo.findAll().stream().map(order -> {
            ResponseDto responseDto=new ResponseDto();
            responseDto.setId(order.getId());
            responseDto.setProduct(order.getProduct());
            responseDto.setQuantity(order.getQuantity());
            responseDto.setPrice(order.getPrice());
            responseDto.setCustomerId(order.getCustomerId());
            responseDto.setOrderType(order.getOrderType());
            responseDto.setOrderStatus(order.getOrderStatus());
            return responseDto;
        }).toList();
    }
    private void processOrder(Order order)
    {
        executorService.submit(() -> {
            try {
                order.setOrderStatus("PROCESSING");
                orderRepo.save(order);

                Thread.sleep(3000);

                order.setOrderStatus("COMPLETED");
                orderRepo.save(order);
            }
            catch (Exception e)
            {
                order.setOrderStatus("FAILED");
                orderRepo.save(order);
            }
        });
    }


}
