package com.muskanchaudhary.learn_mongodb;

import ch.qos.logback.core.net.SyslogOutputStream;
import com.muskanchaudhary.learn_mongodb.entity.Order;
import com.muskanchaudhary.learn_mongodb.repository.OrderRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class SimpleMongoTests {

    @Autowired
    private OrderRepository orderRepository;

    @Test
    public void testCreateOrder(){
        Order order = Order.builder()
                .status("READY")
                .quantity(30)
                .totalPrice(200.0)
                .build();

        order = orderRepository.insert(order);

        System.out.println(order);
    }

    @Test
    public void testtGetOrder(){
        List<Order> orderList = orderRepository.findByStatusAndQuantityGreaterThan("READY",2);

        orderList.forEach(System.out::println);
    }
}
