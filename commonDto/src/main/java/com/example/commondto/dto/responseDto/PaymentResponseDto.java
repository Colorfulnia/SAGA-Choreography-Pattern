package com.example.commondto.dto.responseDto;

import com.example.commondto.enums.PaymentStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/*
 * This is the Payment Response DTO class which is used to send the payment response to the consumer service
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaymentResponseDto {
    private Integer userId;
    private Integer orderId;
    private Integer amount;
    private PaymentStatus paymentStatus;
}
