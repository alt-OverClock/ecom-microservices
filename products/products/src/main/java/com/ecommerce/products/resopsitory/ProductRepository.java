package com.ecommerce.products.resopsitory;



import com.ecommerce.products.models.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByActiveTrue();


    @Query("Select p from Products p where p.active= TRUE and p.product_quantity > 0 and LOWER(p.product_name) LIKE LOWER(CONCAT('%',:keyword ,'%'))")
    List<Product> searchProducts(@Param("keyword") String keyword);

    Optional<Product> findByIdAndActiveTrue(Long product_id);
}
