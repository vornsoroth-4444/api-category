package org.soroth.procuctapi.features.product;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> , JpaSpecificationExecutor<Product> {
//    Page<Product> findProductsByNameContainingIgnoreCase(String name, String description, Pageable pageable , ProductFilter filter);
}
