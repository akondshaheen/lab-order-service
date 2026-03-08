package com.akond.roche.laborderhub.interfaces.rest;

import com.akond.roche.laborderhub.application.usecase.CreateOrderUseCase;
import com.akond.roche.laborderhub.domain.model.Order;
import com.akond.roche.laborderhub.domain.port.OrderRepository;
import com.akond.roche.laborderhub.infrastructure.persistence.OrderEntity;
import com.akond.roche.laborderhub.interfaces.rest.dto.OrderRequest;
import com.akond.roche.laborderhub.interfaces.rest.dto.OrderResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

/**
 *
 */
@RestController
@RequestMapping("/v1/api/orders")
public class OrderController {
    /**
     * OrderRepository: interface that says "save/find Orders".
     * private final OrderRepository repository;
     * Spring magic: at startup, it creates a hidden class that implements this interface.
     * That hidden class has real code to talk to DB.
     * Spring puts that real object here — so we can use it like a class, even though it's an interface.
     * private final OrderRepository repository;
     *
     */
    private final CreateOrderUseCase orderUseCase;

    public OrderController(CreateOrderUseCase orderUseCase) {
        this.orderUseCase = orderUseCase;
    }

    /**
     * Handles POST request to create a new lab order.
     *
     * Flow:
     * - Client sends JSON, e.g. {"patientId": 123, "testType": "Glucose"}
     * - @RequestBody OrderCreationRequest receives the data (only patientId + testType)
     * - We create a new OrderEntity (the class mapped to DB)
     * - Copy the input values to the entity
     * - Call orderRepository.save() → database generates ID and saves the row
     *   (save() returns the entity with the real ID filled in)
     * - Build OrderCreationResponse using the saved entity's data
     * - Return it with HTTP 201 Created
     *  OrderCreationResponse - Return minimal response DTO to front-end: confirms order creation
     *
     * Note:
     *   - Status and createdAt is set defaults in OrderEntity
     *   - We do NOT let client set ID, status or createdAt
     */

    @PostMapping("/create")
    @ResponseStatus(HttpStatus.CREATED)
    public OrderResponse create(@RequestBody OrderRequest orderRequest) {

        Order saved = orderUseCase.create(orderRequest.getPatientId(), orderRequest.getTestType());
        OrderResponse response = new OrderResponse(
                saved.getId(),
                saved.getPatientId(),
                saved.getTestType(),
                saved.getStatus(),
                saved.getCreatedAt()
        );
        return response;
    }
   @GetMapping("/get-all")
    public List <OrderResponse> getOrders(){
       return orderRepository.findAll().stream().map(orderEntity->
        {
            OrderResponse r = new OrderResponse();
            r.setId(orderEntity.getId());
            r.setPatientId(orderEntity.getPatientId());
            r.setTestType(orderEntity.getTestType());
            r.setStatus(orderEntity.getStatus());
            r.setCreatedAt(orderEntity.getCreatedAt());
            return r;
        }).toList();
    }
/*
   @GetMapping("/find/{id}")
    public OrderResponse get(@PathVariable UUID id) {
        OrderEntity order = orderRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Order not found"));
        OrderResponse orderCreationResponse = new OrderResponse();
        orderCreationResponse.setId(order.getId());
        orderCreationResponse.setPatientId(order.getPatientId());
        orderCreationResponse.setStatus(order.getStatus());
        orderCreationResponse.setCreatedAt(order.getCreatedAt());
        orderCreationResponse.setTestType(order.getTestType());
        return orderCreationResponse;
    }

    @GetMapping("/delete/{id}")
    public void delete(@PathVariable UUID id) {
        if (!orderRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found");
        }
        orderRepository.deleteById(id);
    }*/
}
