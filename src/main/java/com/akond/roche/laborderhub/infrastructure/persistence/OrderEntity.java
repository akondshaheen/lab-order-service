package com.akond.roche.laborderhub.infrastructure.persistence;

import com.akond.roche.laborderhub.domain.model.OrderStatus;
import jakarta.persistence.*;
import lombok.Data;

import java.time.Instant;
import java.util.UUID;

/**
 * This class represents a lab order in the database.
 * This class is the "order" we store in DB.
 * @Entity: makes it a table — Spring turns fields into columns (patientId → patient_id column, etc.).
 * @Table(name = "orders"): says "use table called orders" — if missing, Spring uses "Order" (class name) by mistake.
 * @Id + @GeneratedValue: DB gives unique ID automatically.
 * Bottom line: save an order? Just create object, repo.save(order) — done. No SQL.
 * */

@Entity
@Table(name = "orders")
@Data
public class OrderEntity {

    @Id
    private UUID id;

    @Column(name = "patient_id")
    private Long patientId;

    @Column(name = "test_type")
    private String testType;

    @Column(name = "status")
    private String status = OrderStatus.PROCESSING.name();

    @Column(name = "created_at")
    private Instant createdAt;
}
