package com.akond.roche.laborderhub.domain.port;

import com.akond.roche.laborderhub.domain.model.Order;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
/**
 * This is the repository interface used by the business layer.
 * It belongs to the domain (core logic).
 * It defines WHAT we need (save, find, delete).
 * It does NOT know HOW data is stored.
 * No Spring, no JPA here — pure business contract.
 * Note: The business layer defines pure domain models and rules using plain objects and interfaces,
 *       with no ties to frameworks, databases, or CRUD operation logic.
 *       The business layer is in the domain package, under com.akond.roche.laborderhub.domain
 */
public interface OrderRepository {
    Order save(Order order);

    List<Order> findAll();

    Optional<Order> findById(Long id);

    void deleteById(UUID id);
}
