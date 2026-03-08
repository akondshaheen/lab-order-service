package com.akond.roche.laborderhub.application.usecase;

import com.akond.roche.laborderhub.domain.model.Order;
import com.akond.roche.laborderhub.domain.port.EventPublisher;
import com.akond.roche.laborderhub.domain.port.OrderRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

/**
 * It is a service class that holds all the business logic of the Order create controller
 */
@Service
public class CreateOrderUseCase {
    /**
     * We use OrderRepository (interface).
     * Spring creates the real object: OrderRepository repository = new JpaOrderRepository(...)
     * and injects it here automatically at runtime.
     * So even if we declare OrderRepository,
     * the actual object is JpaOrderRepository.
     */

    /**
     * We declare OrderRepository and EventPublisher as an interface type.
     * In Java, an interface can hold a reference to any class that implements it.
     * JpaOrderRepository implements OrderRepository.
     * <p>
     * At runtime, Spring creates:
     * private final OrderRepository = new JpaOrderRepository(...)
     * private final EventPublisher = new RabbitEventPublisher(...)
     * <p>
     * Then Spring calls this constructor and injects those objects here.
     * That is constructor-based dependency injection.
     */


    private final OrderRepository orderRepository;
    private final EventPublisher eventPublisher;

    public CreateOrderUseCase(OrderRepository orderRepository, EventPublisher eventPublisher) {
        this.orderRepository = orderRepository;
        this.eventPublisher = eventPublisher;
    }


    /**
     * Creates a new laboratory Order for a patient and publishes an event
     * indicating that the order has been created.
     *
     * @Transactional explanation:
     * The @Transactional annotation (from Spring's transaction management)
     * ensures that all database operations inside this method are executed
     * within a single database transaction.
     * <p>
     * This means:
     * 1. A transaction is opened when the method starts.
     * 2. All database operations inside the method participate in that same transaction.
     * 3. If the method completes successfully, the transaction is COMMITTED
     * and the changes are permanently saved in the database.
     * 4. If any runtime exception occurs during execution, the transaction
     * is automatically ROLLED BACK, meaning the database changes are undone.
     * <p>
     * In this method specifically:
     * - The Order entity is saved using orderRepository.save(order).
     * - Because the method is transactional, the save operation is part of the transaction.
     * - If something fails later in the method, the order will not remain partially stored
     * in the database.
     * <p>
     * Steps performed by this method:
     * 1. Input validation
     * - Ensures that both patientId and testType are provided.
     * - If either is null, the method throws an IllegalArgumentException.
     * 2. Order creation
     * - A new Order domain object is instantiated with the provided data.
     * 3. Persistence
     * - The orderRepository.save(order) call stores the order in the database.
     * - The returned value (saved) represents the persisted entity.
     * 4. Event publishing
     * - After the order is created, an event is published using eventPublisher.
     * - This sends a message (typically to a message broker like RabbitMQ)
     * - so other services or components can react to the new order.
     * 5. Return value
     * - The persisted Order entity is returned to the caller.
     **/
    @Transactional
    public Order create(Long patientId, String testType) {
        if (patientId == null || testType == null) {
            throw new IllegalArgumentException("Invalid input");
        }
        Order order = new Order(patientId, testType);
        Order saved = orderRepository.save(order);
        eventPublisher.publishOrderCreationEvent(order);
        return saved;
    }
}
