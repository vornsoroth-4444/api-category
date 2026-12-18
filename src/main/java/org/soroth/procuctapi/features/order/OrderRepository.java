package org.soroth.procuctapi.features.order;

import org.soroth.procuctapi.features.order.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface OrderRepository extends JpaRepository<Order , UUID> {
}
