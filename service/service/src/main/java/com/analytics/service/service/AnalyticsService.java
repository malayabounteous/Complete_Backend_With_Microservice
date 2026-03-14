package com.analytics.service.service;

import com.analytics.service.model.Analytic;
import com.analytics.service.model.Order;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class AnalyticsService {

    private AnalyticsClient analyticsClient;
    public AnalyticsService(AnalyticsClient analyticsClient)
    {
        this.analyticsClient=analyticsClient;

    }

    public Collection<Order>allOrder(String token)
    {
        System.out.println("inside all order of analytics service");
        return analyticsClient.getAll(token);

    }

    public double calculateTotalRevenue(String token)
    {
         Collection<Order>allOrders=allOrder(token);

        return allOrders.stream().filter((order)->order.getOrderStatus().equals("COMPLETED")).
                mapToDouble(o->o.getPrice()*o.getQuantity()).sum();
    }
    public Map<String,Long> countTotalOrder(String token)
    {
        Collection<Order>allOrders=allOrder(token);

        Long completed= allOrders.stream().filter(o->o.getOrderStatus().equals("COMPLETED")).count();
        Long failed= allOrders.stream().filter(o->o.getOrderStatus().equals("FAILED")).count();
        Map<String,Long> res=new HashMap<>();
        res.put("COMPLETED",completed);
        res.put("FAILED",failed);
        return res;
    }
    public Map<String,Long> buyAndSell(String token)
    {
        Collection<Order>allOrders=allOrder(token);

        Long buy= allOrders.stream().filter(o->o.getOrderType().equals( "BUY")).count();
        Long sell= allOrders.stream().filter(o->o.getOrderType().equals("SELL")).count();
        Map<String,Long> res=new HashMap<>();
        res.put("BUY",buy);
        res.put("SELL",sell);
        return res;
    }
    public List<Long> topCostumer(String token)
    {
        Collection<Order>allOrders=allOrder(token);

        Map<Long,List<Order>> res=allOrders.stream().collect(Collectors.groupingBy(Order::getCustomerId));

        List<Long>ans=res.entrySet().stream().sorted((a,b)->{
            double sumA=a.getValue().stream().filter(o->o.getOrderStatus().equals("FAILED")).mapToDouble(o->o.getPrice()*o.getQuantity()).sum();
            double sumB=b.getValue().stream().filter(o->o.getOrderStatus().equals("COMPLETED")).mapToDouble(o->o.getPrice()*o.getQuantity()).sum();
            return Double.compare(sumA,sumB);
        }).map(o->o.getKey()).toList();
        return ans;

    }
    public Map<String, List<Order>> orderByStatus(String token)
    {
        Collection<Order>allOrders=allOrder(token);

        Map<String, List<Order>> res=new HashMap<>();

        res.put("NEW",allOrders.stream().filter(o->o.getOrderStatus().equals("NEW")).toList());
        res.put("PROCESSING",allOrders.stream().filter(o->o.getOrderStatus().equals("PROCESSING")).toList());
        res.put("COMPLETED",allOrders.stream().filter(o->o.getOrderStatus().equals("COMPLETED")).toList());
        res.put("FAILED",allOrders.stream().filter(o->o.getOrderStatus().equals("FAILED")).toList());
        return res;
    }
    public Analytic analytics(String token)
    {
//        System.out.println("Total Revenue: "+calculateTotalRevenue());
//        System.out.println("Total Order: "+countTotalOrder());
//        System.out.println("Buy and Sell: "+buyAndSell());
//        System.out.println("Order by Status: "+orderByStatus());
//        System.out.println("Top Costumer: "+topCostumer());
        Analytic analytic=new Analytic();
        analytic.setTotalRevenue(calculateTotalRevenue(token));
        analytic.setTotalOrder(countTotalOrder(token));
        analytic.setBuySell(buyAndSell(token));
        analytic.setTopCostumers(topCostumer(token));
        analytic.setOrderByStatus(orderByStatus(token));
        return analytic;
    }
}
