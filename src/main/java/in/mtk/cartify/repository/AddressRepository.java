package in.mtk.cartify.repository;

import in.mtk.cartify.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AddressRepository extends JpaRepository<Address,Long> {

    boolean existsByUserIdAndIsActiveTrue(Long userId);

    Optional<Address> findByIdAndUserIdAndIsActiveTrue(Long id, Long userId);

    List<Address> findAllByUserIdAndIsActiveTrue(Long userId);

    Address findByUserIdAndIsDefaultTrueAndIsActiveTrue(Long userId);
}
