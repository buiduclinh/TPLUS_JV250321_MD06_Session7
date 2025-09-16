package ra.edu.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ra.edu.model.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {
}
