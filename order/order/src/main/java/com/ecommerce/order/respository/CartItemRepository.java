package com.ecommerce.order.respository;


import com.ecommerce.order.models.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    CartItem findByUserIDAndProductID(String userID, String productID);

    void deleteByUserIDAndProductID(String userID, String productID);

    List<CartItem> findByUserID(String userID);

    void deleteByUserID(String userID);

}
