package com.muskanchaudhary.learn_mongodb;

import ch.qos.logback.core.net.SyslogOutputStream;
import com.muskanchaudhary.learn_mongodb.entity.Order;
import com.muskanchaudhary.learn_mongodb.repository.OrderRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.test.context.SpringBootTest;
<<<<<<< HEAD
=======
import org.springframework.data.domain.PageRequest;

import java.awt.print.Pageable;
import java.util.List;
>>>>>>> branch1

@SpringBootTest
public class SimpleMongoTests {

    @Autowired
    private OrderRepository orderRepository;

    @Test
    public void testCreateOrder(){
<<<<<<< HEAD
        Order order = Order.builder()
                .status("READY")
                .quantity(30)
                .totalPrice(200.0)
                .build();

        order = orderRepository.insert(order);

        System.out.println(order);
=======

        for(int i = 0;i<10;i++) {
            Order order = Order.builder()
                    .status("READY")
                    .quantity(2*i)
                    .totalPrice(100 * i)
                    .build();

            order = orderRepository.insert(order);

        }

//        System.out.println(order);
    }

    @Test
    public void testtGetOrder(){
//        List<Order> orderList = orderRepository.findByStatusAndQuantityGreaterThan("READY",2);
//        List<Order> orderList = orderRepository.findOrdersByStatusAndPrice("READY",10);
        PageRequest pageable = PageRequest.of(0,5);
        List<Order> orderList = orderRepository.findAll(pageable).toList();
        orderList.forEach(System.out::println);
    }

    @Test
    public  void deleteOrder(){
        List<Order> orderList = orderRepository.findOrdersByStatusAndPrice("READY",10);

        orderRepository.deleteAll(orderList);

         orderList = orderRepository.findOrdersByStatusAndPrice("READY",10);

        orderList.forEach(System.out::println);//should be empty
>>>>>>> branch1
    }
}
