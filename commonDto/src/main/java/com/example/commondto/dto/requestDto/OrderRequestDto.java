package com.example.commondto.dto.requestDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/*
    * This is the Order Request DTO class which is used to send the request to the order service
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderRequestDto {

    private Integer userId;

    private Integer productId;

    private Integer amount;

    private Integer orderId;

}
