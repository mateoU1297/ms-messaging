package com.pragma.messaging.application.services;

import com.pragma.messaging.application.dto.OrderReadyEvent;
import com.pragma.messaging.infrastructure.config.RabbitMQConfig;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderReadyConsumer {

    private final SmsService smsService;

    @RabbitListener(queues = RabbitMQConfig.ORDER_READY_QUEUE)
    public void handleOrderReady(OrderReadyEvent event) {
        log.info("Received order ready event for order: {}", event);

        String message = String.format(
                "Tu pedido #%d está listo para recoger. " +
                        "Tu PIN de seguridad es: %s",
                event.getOrderId(),
                event.getSecurityPin()
        );

        smsService.sendSms(event.getClientPhone(), message);
        log.info("SMS sent to client: {}", event.getClientId());
    }
}
