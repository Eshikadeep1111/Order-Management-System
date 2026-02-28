package com.example.Order.util;
import com.example.Order.Model.Order;
import org.springframework.stereotype.Component;

import java.io.FileWriter;
import java.io.IOException;
@Component
public class FileLogger {
    public synchronized void log(Order order){
        try (FileWriter fw = new FileWriter("orders.log",true)){
            fw.write(order.getOrderId()+ " : " + order.getStatus() + "\n");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
