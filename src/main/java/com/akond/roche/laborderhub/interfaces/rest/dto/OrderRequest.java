package com.akond.roche.laborderhub.interfaces.rest.dto;

import lombok.Data;

/** OrderCreationRequest: what the client sends to make a new order.
 * Only needs patient ID and test type — rest is auto-filled.
 * @Data from Lombok: automatically adds getters, setters, toString, equals/hashCode.
 * Makes DTO clean — no boilerplate code needed.
 */

@Data
public class OrderRequest {
    private Long patientId;
    private String testType;
}
