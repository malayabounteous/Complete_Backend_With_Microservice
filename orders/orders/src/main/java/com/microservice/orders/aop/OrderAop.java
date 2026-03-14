package com.microservice.orders.aop;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class OrderAop {

    private long startTimeofGetAllOrders;
    private long startTimeofGetById;
    private long startTimeOfAddOrder;

    @Before("execution(* com.microservice.orders.controller.AdminController.getAll())")
    public void beforeGetByAll() {
        startTimeofGetAllOrders = System.currentTimeMillis();
        System.out.println("Calling get all orders method ");
    }

    @After("execution(* com.microservice.orders.controller.AdminController.getAll())")
    public void afterGetByAll() {
        long endTime = System.currentTimeMillis();
        long executionTime = endTime - startTimeofGetAllOrders;
        System.out.println("After calling get all orders method. Execution time: " + executionTime + " ms");
    }

    @Before("execution(* com.microservice.orders.controller.TraderController.getAll())")
    public void beforeGetById() {
        startTimeofGetById = System.currentTimeMillis();
        System.out.println("Calling get order by id method ");
    }

    @After("execution(* com.microservice.orders.controller.TraderController.getAll())")
    public void afterGetById() {
        long executionTine = System.currentTimeMillis() - startTimeofGetById;
        System.out.println("After calling get order by id method. Execution time: " + executionTine + " ms");
    }

    @Before("execution(* com.microservice.orders.controller.TraderController.addOrder(..))")
    public void beforeAddOrder()
    {
        startTimeOfAddOrder = System.currentTimeMillis();
        System.out.println("Calling add order method ");
    }
    @After("execution(* com.microservice.orders.controller.TraderController.addOrder(..))")
    public void afterAddOrder()
    {
        long executionTime = System.currentTimeMillis() - startTimeOfAddOrder;
        System.out.println("After calling add order method. Execution time: " + executionTime + " ms");
    }

}
