package com.muskanchaudhary.learn_mongodb.repository;

import com.muskanchaudhary.learn_mongodb.entity.Order;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface OrderRepository extends MongoRepository<Order,String> {
    com.muskanchaudhary.learn_mongodb.entity.Order insert(com.muskanchaudhary.learn_mongodb.entity.Order order);

    List<Order> findByStatusAndQuantityGreaterThan(String status,Integer quantity);
}
