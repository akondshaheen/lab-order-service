package com.akond.roche.laborderhub.infrastructure.persistence;

import com.akond.roche.laborderhub.domain.model.Order;
import com.akond.roche.laborderhub.domain.port.OrderRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
/**
 * This class is the concrete implementation of the OrderRepository interface, which
 * is defined in the domain layer (under com.akond.roche.laborderhub.domain).
 * The domain layer, representing the business logic, only knows about the abstract OrderRepository interface.
 * This JpaOrderRepository class delegates actual database operations to SpringDataOrderRepository (a JPA repository in the infrastructure layer).
 * In this way, the business logic remains separate from the database concerns,
 * and this class acts as the bridge between the domain and the database.```
*/
@Repository //to create an object of JpaOrderRepository when the application starts, so it can be used inside CreateOrderUseCase
public class JpaOrderRepository implements OrderRepository {
    private final SpringDataOrderRepository springDataOrderRepository;

    /**
     * Spring injects JpaOrderRepository object through the constructor.
     * @param springDataOrderRepository
     */
    public JpaOrderRepository(SpringDataOrderRepository springDataOrderRepository) {
        this.springDataOrderRepository = springDataOrderRepository;
    }

    @Override
    public Order save(Order order) {
        OrderEntity entity = OrderMapper.toEntity(order);
        OrderEntity save = springDataOrderRepository.save(entity);
        return OrderMapper.toDomain(save);
    }

    @Override
    public List<Order> findAll() {
        return List.of();
    }

    @Override
    public Optional<Order> findById(Long id) {
        return Optional.empty();
    }

    @Override
    public void deleteById(UUID id) {

    }
}
