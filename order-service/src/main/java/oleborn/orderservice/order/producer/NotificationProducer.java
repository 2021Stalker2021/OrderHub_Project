package oleborn.orderservice.order.producer;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import oleborn.orderservice.order.domain.dto.OrderCreatedEvent;
import org.springframework.amqp.rabbit.connection.CorrelationData;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import java.util.UUID;

import static oleborn.orderservice.order.config.ProducerRabbitConfig.EXCHANGE_NOTIFICATIONS;
import static oleborn.orderservice.order.config.ProducerRabbitConfig.ROUTING_KEY_NOTIFICATIONS;

@Component
@Slf4j
@RequiredArgsConstructor
public class NotificationProducer {

    private final RabbitTemplate rabbitTemplate;

    public void sendOrderNotification(OrderCreatedEvent event) {

        CorrelationData correlationData = new CorrelationData(UUID.randomUUID().toString());

        log.info("Отправка OrderCreatedEvent: orderId: {}, correlationId: {}", event.orderId(), correlationData.getId());

        rabbitTemplate.convertAndSend(
                EXCHANGE_NOTIFICATIONS,
                ROUTING_KEY_NOTIFICATIONS,
                event,
                correlationData
        );
    }
}
