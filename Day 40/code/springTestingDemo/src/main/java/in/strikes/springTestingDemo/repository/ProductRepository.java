package in.saurabh_yadav.springTestingDemo.repository;

import in.saurabh_yadav.springTestingDemo.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {

    boolean existsByName(String name);
}


