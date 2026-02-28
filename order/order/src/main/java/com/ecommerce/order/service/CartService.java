package com.ecommerce.order.service;




import com.ecommerce.order.dto.CartItemRequest;
import com.ecommerce.order.models.CartItem;

import java.util.List;

public interface CartService {

    public boolean addToCart(String userid, CartItemRequest cartitemRequest);
    public boolean deleteItemFromCart(String userid , Long ProductId);
    public List<CartItem> getAllItems(String userId);
    public void clearCart(String userId);
}
