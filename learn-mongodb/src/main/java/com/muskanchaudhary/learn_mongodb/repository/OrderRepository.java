package com.muskanchaudhary.learn_mongodb.repository;

import org.springframework.core.annotation.Order;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface OrderRepository extends MongoRepository<Order,String> {
    com.muskanchaudhary.learn_mongodb.entity.Order insert(com.muskanchaudhary.learn_mongodb.entity.Order order);
}
