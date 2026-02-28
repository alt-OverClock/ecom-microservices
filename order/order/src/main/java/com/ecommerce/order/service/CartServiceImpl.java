package com.ecommerce.order.service;


import com.ecommerce.order.clients.ProductServiceClient;
import com.ecommerce.order.clients.UserServiceClient;
import com.ecommerce.order.dto.CartItemRequest;
import com.ecommerce.order.dto.ProductResponse;
import com.ecommerce.order.dto.UserResponse;
import com.ecommerce.order.models.CartItem;
import com.ecommerce.order.respository.CartItemRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class CartServiceImpl implements CartService {


    private final CartItemRepository cartItemRepository ;
    private final ProductServiceClient productServiceClient ;
    private final UserServiceClient userServiceClient ;
    @Override
    @CircuitBreaker(name="productService" , fallbackMethod = "addToCartFallback")
    public boolean addToCart(String userid, CartItemRequest cartitemRequest) {
         //look for product
      ProductResponse productResponse = productServiceClient.getProductDetails(String.valueOf(cartitemRequest.getProduct_id()));
      if(productResponse == null) return false ;
      if(productResponse.getProduct_quantity() < cartitemRequest.getQuantity())
            return false ;
      UserResponse userResponse= userServiceClient.getUserDetails(userid);
       if(userResponse== null)
           return false ;
       CartItem existingCartItem = cartItemRepository.findByUserIDAndProductID(userid, String.valueOf(cartitemRequest.getProduct_id()));
        ProductResponse pr = productServiceClient.getProductDetails(String.valueOf(cartitemRequest.getProduct_id()));
        if(existingCartItem!=null){
            //update cart item


            existingCartItem.setQuantity(existingCartItem.getQuantity()+cartitemRequest.getQuantity());
            existingCartItem.setPrice(pr.getPrice().multiply(BigDecimal.valueOf(existingCartItem.getQuantity())));
            cartItemRepository.save(existingCartItem);
        }else{
            //create one item
            CartItem cartItem = new CartItem();
            cartItem.setUserID(userid);
            cartItem.setProductID(String.valueOf(cartitemRequest.getProduct_id()));
            cartItem.setQuantity(cartitemRequest.getQuantity());
            cartItem.setPrice(pr.getPrice().multiply(BigDecimal.valueOf(cartItem.getQuantity())));
            cartItemRepository.save(cartItem);
        }
        return true ;
    }

    public boolean addToCartFallback(String userid , CartItemRequest cartItemRequest, Exception exception){
        System.out.println("FALLBACK CALLED");
        return false ;
    }
    @Override
    public boolean deleteItemFromCart(String userid, Long productId) {
       CartItem cartItem = cartItemRepository.findByUserIDAndProductID(userid , String.valueOf(productId));
        if(cartItem!=null){
            cartItemRepository.delete(cartItem);
            return true ;
        }
        return false;
    }
    @Override
    public List<CartItem> getAllItems(String userId) {
        return cartItemRepository.findByUserID(userId);
    }

    @Override
    public void clearCart(String userId) {
        cartItemRepository.deleteByUserID(userId);
    }

}
