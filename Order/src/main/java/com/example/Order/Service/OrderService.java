package com.example.Order.Service;
import com.example.Order.Model.Order;
import java.util.List;
public interface OrderService {
    Order createOrder(Order order);
    List<Order> getAllOrders();

}
