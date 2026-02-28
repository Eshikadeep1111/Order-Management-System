package com.example.Order.Controller;
import com.example.Order.Model.Order;
import com.example.Order.Service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/orders")

public class OrderController {
    @Autowired
    private OrderService service;
    @PostMapping
    public Order create(@RequestBody Order order){
        return service.createOrder(order);
    }
    @GetMapping
    public List<Order> getAll(){
        return service.getAllOrders();
    }

}
