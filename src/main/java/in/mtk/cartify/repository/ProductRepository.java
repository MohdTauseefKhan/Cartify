package in.mtk.cartify.repository;

import in.mtk.cartify.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {

    Page<Product> findByNameContainingIgnoreCaseAndActiveTrue(String name, Pageable pageable);

    List<Product> findByActiveTrue();

    boolean existsByCategoryIdAndActiveTrue(Long id);

    Optional<Product> findByIdAndActiveTrue(Long id);

}
