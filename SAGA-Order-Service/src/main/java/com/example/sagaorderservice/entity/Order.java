package com.example.sagaorderservice.entity;

import com.example.commondto.enums.OrderStatus;
import com.example.commondto.enums.PaymentStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Table(name = "purchase_order")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Order {
    @Id
    @GeneratedValue(strategy = javax.persistence.GenerationType.IDENTITY)
    private Integer orderId;
    private Integer userId;
    private Integer productId;
    private Integer amount;
    private Integer price;

    @Enumerated(EnumType.STRING) //Storing as enum string so that we can easily query the database
    private OrderStatus orderStatus;

    @Enumerated(EnumType.STRING)
    private PaymentStatus paymentStatus;
}
