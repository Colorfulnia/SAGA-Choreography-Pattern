package com.example.commondto.event;

import com.example.commondto.dto.requestDto.PaymentRequestDto;
import com.example.commondto.enums.PaymentStatus;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.UUID;

/*
 * This is the Payment event class which represents the order event
 */
@NoArgsConstructor
@Data
public class PaymentEvent implements Event {
    private UUID paymentEventId = UUID.randomUUID(); // generates a random UUID
    private Date paymentEventDate = new Date(); // generates the current date
    private PaymentRequestDto paymentRequestDto;  // payment request dto
    private PaymentStatus paymentStatus;  // payment status

    @Override
    public UUID getEventId() {
        return paymentEventId;
    } // returns the event id

    @Override
    public Date getEventDate() {
        return paymentEventDate;
    } // returns the event date

    public PaymentEvent(PaymentRequestDto paymentRequestDto, PaymentStatus paymentStatus) {
        this.paymentRequestDto = paymentRequestDto;
        this.paymentStatus = paymentStatus;
    } // constructor for PaymentRequestDto and PaymentStatus
}
