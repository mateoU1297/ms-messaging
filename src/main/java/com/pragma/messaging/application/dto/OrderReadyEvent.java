package com.pragma.messaging.application.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderReadyEvent {
    private Long orderId;
    private Long clientId;
    private String clientPhone;
    private String securityPin;
}