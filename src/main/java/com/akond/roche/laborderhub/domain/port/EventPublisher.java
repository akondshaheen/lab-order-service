package com.akond.roche.laborderhub.domain.port;

import com.akond.roche.laborderhub.domain.model.Order;

public interface EventPublisher {
    void publishOrderCreationEvent(Order order);
}
