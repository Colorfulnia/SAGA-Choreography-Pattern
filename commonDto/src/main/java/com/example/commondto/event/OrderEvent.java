package com.example.commondto.event;

import com.example.commondto.dto.requestDto.OrderRequestDto;
import com.example.commondto.enums.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.UUID;

/*
    * This is the Order event class which represents the order event
 */
@NoArgsConstructor
@Data
public class OrderEvent implements Event {
    private UUID orderEventId = UUID.randomUUID(); // generates a random UUID
    private Date orderEventDate = new Date(); // generates the current date
    private OrderRequestDto orderRequestDto; // order request dto
    private OrderStatus orderStatus; // order status

    @Override
    public UUID getEventId() {
        return orderEventId;
    } // returns the event id

    @Override
    public Date getEventDate() {
        return orderEventDate;
    } // returns the event date


    public OrderEvent(OrderRequestDto orderRequestDto, OrderStatus orderStatus) {
        this.orderRequestDto = orderRequestDto;
        this.orderStatus = orderStatus;
    } // constructor for OrderRequestDto and OrderStatus
}
