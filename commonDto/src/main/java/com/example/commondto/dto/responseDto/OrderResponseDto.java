package com.example.commondto.dto.responseDto;

import com.example.commondto.enums.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/*
        * This is the Order Response DTO class which is used to send the order response to the consumer service
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderResponseDto {

        private Integer userId;

        private Integer productId;

        private Integer amount;

        private Integer orderId;

        private OrderStatus orderStatus;

}
