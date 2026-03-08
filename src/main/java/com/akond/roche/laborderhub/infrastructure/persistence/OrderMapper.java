package com.akond.roche.laborderhub.infrastructure.persistence;

import com.akond.roche.laborderhub.domain.model.Order;
import com.akond.roche.laborderhub.domain.model.OrderStatus;
import com.akond.roche.laborderhub.interfaces.rest.dto.OrderRequest;
import com.akond.roche.laborderhub.interfaces.rest.dto.OrderResponse;

/**
 * In LabOrder, we keep two separate representations of an order.
 *
 * 1) Order Template class → this is our business template.
    - It contains the default values (id, status, createdAt).
    - It defines how our system understands an order.
 * 2) OrderEntity → this is the database representation.
    - It has no business logic.
    - It only exists so JPA can store data in PostgreSQL.
 *
 * We keep them separate on purpose.
 * The database should NOT control business(base) rules.
 * The Order class controls defaults and core behavior.
 *
 * This mapper connects those two worlds.
 * Whenever we save to DB or read from DB,
 * we convert here.
 */
public final class OrderMapper {

    /**
     * This constructor is private because this class
     * is only a helper for static conversion methods.
     * We never create an object of OrderMapper.
     **/
    private OrderMapper() {
        // prevent instantiation
    }

    /**
     * This method converts our business template (Order)
     * into a database object (OrderEntity).
     * Flow when creating an order:
       - OrderRequest → Order (defaults applied here)
       - Order → OrderEntity (prepared for database)
     * So this method is responsible only for
     * preparing the Order to be stored in PostgreSQL.
     * @param order - request send by customer
     * @return
     */
    // Request -> Entity
    public static OrderEntity toEntity(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("OrderRequest cannot be null");
        }

        OrderEntity entity = new OrderEntity();
        entity.setId(order.getId());
        entity.setPatientId(order.getPatientId());
        entity.setTestType(order.getTestType());
        entity.setStatus(order.getStatus().name());
        entity.setCreatedAt(order.getCreatedAt());
        return entity;
    }

    /**
     *  This method converts the database object back
     *  into our business Order template.
     *
     *  Flow when reading from DB:
     *  PostgreSQL → OrderEntity → Order
     *
     *  The application does NOT work with OrderEntity.
     *  It works only with Order.
     *
     *  So this method brings database data back
     *  into our system format.
     * @param entity
     * @return
     */
    // Entity -> Response
    public static Order toDomain(OrderEntity entity) {
        if (entity == null) {
            throw new IllegalArgumentException("OrderEntity cannot be null");
        }

        return new Order(
                entity.getId(),
                entity.getPatientId(),
                entity.getTestType(),
                OrderStatus.valueOf(entity.getStatus()),
                entity.getCreatedAt()
        );
    }

}
