package in.mtk.cartify.repository;

import in.mtk.cartify.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order,Long> {
}
