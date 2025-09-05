package com.example.commondto.dto.requestDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/*
 * This is the Payment Request DTO class which is used to send the request to the payment service
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaymentRequestDto {
    private Integer userId;
    private Integer orderId;
    private Integer amount;
}
