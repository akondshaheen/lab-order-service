package com.akond.roche.laborderhub.interfaces.rest.dto;

import com.akond.roche.laborderhub.domain.model.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.Instant;
import java.util.UUID;


/* OrderCreationResponse: what we return after creating an order.
 Job: shows client the full details — ID (auto-made), patient, test type, status, time.
 @Data: adds getters/setters/toString automatically — no extra code needed.*/

/**
 * OrderCreationResponse: what we return after creating an order.
 *  Job: shows client the full details — ID (auto-made), patient, test type, status, time.
 *  @Data: adds getters/setters/toString automatically — no extra code needed.
 */
@Data
@AllArgsConstructor
public class OrderResponse {
    private UUID id;
    private Long patientId;
    private String testType;
    private OrderStatus status;
    private Instant createdAt;
}
