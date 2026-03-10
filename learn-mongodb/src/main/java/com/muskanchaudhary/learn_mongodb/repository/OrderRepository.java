package com.muskanchaudhary.learn_mongodb.repository;

<<<<<<< HEAD
import org.springframework.core.annotation.Order;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface OrderRepository extends MongoRepository<Order,String> {
    com.muskanchaudhary.learn_mongodb.entity.Order insert(com.muskanchaudhary.learn_mongodb.entity.Order order);
=======
import com.muskanchaudhary.learn_mongodb.entity.Order;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import java.util.List;
import java.util.Queue;

public interface OrderRepository extends MongoRepository<Order,String> {
    com.muskanchaudhary.learn_mongodb.entity.Order insert(com.muskanchaudhary.learn_mongodb.entity.Order order);

    List<Order> findByStatusAndQuantityGreaterThan(String status,Integer quantity);
    List<Order> findByStatusAndQuantityGreaterThanOrderByCreatedAtDesc(String status, Integer quantity);

    @Query("{ 'status': ?0, 'totalPrice': { $gte: ?1 } }")
    List<Order> findOrdersByStatusAndPrice(String status, double price);
>>>>>>> branch1
}
