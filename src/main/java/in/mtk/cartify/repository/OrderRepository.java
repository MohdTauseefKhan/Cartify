package in.mtk.cartify.repository;

import in.mtk.cartify.entity.Order;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order,Long> {

    @EntityGraph(attributePaths = {"orderItems","orderItems.product"})
    List<Order> findAllByUserId(Long userId);
}
