package com.akond.roche.laborderhub.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.Instant;
import java.util.UUID;

@Data
@AllArgsConstructor
public class Order {
    private UUID id;
    private Long patientId;
    private String testType;
    private OrderStatus status;
    Instant createdAt;

    public Order(Long patientId, String testType) {
        this.id = UUID.randomUUID();
        this.patientId = patientId;
        this.testType = testType;
        this.status=OrderStatus.PROCESSING;
        this.createdAt=Instant.now();
    }
}
