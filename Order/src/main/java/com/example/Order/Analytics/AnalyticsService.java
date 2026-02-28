package com.example.Order.Analytics;
import com.example.Order.Model.*;
import com.example.Order.Repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.stream.Collectors;
@Service
public class AnalyticsService {
    @Autowired
    private OrderRepository repository;
    public double totalAmount(){
        return repository.findAll()
                .stream()
                .mapToDouble(Order::getAmount)
                .sum();
    }
    public Map<OrderType,Long> buyVsSell(){
        return repository.findAll()
                .stream()
                .collect(Collectors.groupingBy(Order::getType,Collectors.counting()));
    }
}
