package com.muskanchaudhary.learn_mongodb.entity;


import lombok.Builder;
import lombok.Data;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
<<<<<<< HEAD
=======
import org.springframework.data.mongodb.core.index.CompoundIndex;
>>>>>>> branch1
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Builder
@Data
@Document(collection = "orders")
<<<<<<< HEAD
=======
@CompoundIndex(name = "idx_quanity_status",def = "{'quantity' : 1,'status' : 1}" )
>>>>>>> branch1
public class Order {
    @Id
    private String id;

    private Integer quantity;
    private double totalPrice;

    @Indexed
    private String status;

    @CreatedDate
    private LocalDateTime createdAt;

    @LastModifiedDate
    private LocalDateTime updateAt;

}
