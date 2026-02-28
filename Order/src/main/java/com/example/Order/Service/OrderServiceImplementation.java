package com.example.Order.Service;

import com.example.Order.Model.*;
import com.example.Order.Repository.OrderRepository;
import com.example.Order.util.FileLogger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository.*;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.*;
@Service
public class OrderServiceImplementation implements OrderService {
    @Autowired
    private OrderRepository repository;
    @Autowired
    private FileLogger logger;
    private ExecutorService executor = Executors.newFixedThreadPool(3);

    @Override

    public Order createOrder(Order order) {
        repository.save(order);
        executor.submit(() -> processOrder(order));
        return order;
    }
    private void processOrder(Order order){
        try{
            order.setStatus(OrderStatus.PROCESSING );
            Thread.sleep(2000);
            order.setStatus(OrderStatus.COMPLETED);
            logger.log(order);

            }catch(Exception e){
            order.setStatus(OrderStatus.FAILED);
        }
    }
    @Override
    public List<Order> getAllOrders() {
        return new ArrayList<>(repository.findAll());
    }
}
