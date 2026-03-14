package com.analytics.service.model;

import java.util.List;
import java.util.Map;

public class Analytic {
    private double totalRevenue;
    private Map<String,Long> totalOrder;
    private Map<String,Long> buySell;
    private Map<String, List<Order>>orderByStatus;
    private List<Long> topCostumers;

    public double getTotalRevenue() {
        return totalRevenue;
    }

    public void setTotalRevenue(double totalRevenue) {
        this.totalRevenue = totalRevenue;
    }

    public Map<String, Long> getTotalOrder() {
        return totalOrder;
    }

    public void setTotalOrder(Map<String, Long> totalOrder) {
        this.totalOrder = totalOrder;
    }

    public Map<String, Long> getBuySell() {
        return buySell;
    }

    public void setBuySell(Map<String, Long> buySell) {
        this.buySell = buySell;
    }

    public Map<String, List<Order>> getOrderByStatus() {
        return orderByStatus;
    }

    public void setOrderByStatus(Map<String, List<Order>> orderByStatus) {
        this.orderByStatus = orderByStatus;
    }

    public List<Long> getTopCostumers() {
        return topCostumers;
    }

    public void setTopCostumers(List<Long> topCostumers) {
        this.topCostumers = topCostumers;
    }
}
