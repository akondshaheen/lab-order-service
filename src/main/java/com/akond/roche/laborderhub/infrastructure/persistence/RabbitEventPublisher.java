package com.akond.roche.laborderhub.infrastructure.persistence;

import com.akond.roche.laborderhub.domain.model.Order;
import com.akond.roche.laborderhub.domain.port.EventPublisher;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;


/**
 *  This class is the RabbitMQ implementation of EventPublisher.
 *  The business layer (EventPublisher-in business layer) only knows EventPublisher (interface).
 *  It does NOT know anything about RabbitMQ.
 *
 *  Spring injects RabbitTemplate here.
 *  RabbitTemplate is the helper class that actually sends messages to RabbitMQ.
 *
 *  When publishOrderCreated() is called by the UseCase,
 *  this class sends the Order object to RabbitMQ
 *  using:
 *    exchange = "order.exchange"
 *    routing key = "order.created"
 *
 *  So flow is:
 *  UseCase → EventPublisher (interface)
 *           → RabbitEventPublisher (this class)
 *           → RabbitMQ
 *
 *  This keeps messaging logic outside the business layer.
 */
@Component
public class RabbitEventPublisher implements EventPublisher {
    private final RabbitTemplate rabbitTemplate;

    public RabbitEventPublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    /**
     *  This method sends the given Order object to RabbitMQ.
     *  "order.exchange" is the exchange name.
     *  "order.created" is the routing key used to decide which queue receives the message.
     *  convertAndSend() converts the Java object into a message (JSON)
     *  and publishes it to RabbitMQ.
     *  @param order
     */
    @Override
    public void publishOrderCreationEvent(Order order) {
        rabbitTemplate.convertAndSend("order.exchange", "order.created", order);
    }
}
