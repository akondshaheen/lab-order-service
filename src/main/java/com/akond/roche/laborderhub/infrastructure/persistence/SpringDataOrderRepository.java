package com.akond.roche.laborderhub.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

/**
 * This interface extends JpaRepository so we get ready-made CRUD operations
 * like save(), findById(), delete() without writing SQL manually.
 * Spring Data JPA automatically generates the implementation at runtime.
 * It maps Java objects (OrderEntity) to database tables and converts
 * method calls into SQL queries behind the scenes.
 * So instead of writing INSERT, SELECT, UPDATE, DELETE queries,
 * we just call repository methods and JPA handles the database interaction.
 */
public interface SpringDataOrderRepository extends JpaRepository<OrderEntity, UUID> {

}
