package com.ecommerce.order.controller;



import com.ecommerce.order.dto.CartItemRequest;
import com.ecommerce.order.models.CartItem;
import com.ecommerce.order.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    @Autowired
    CartService cartService ;

    @PostMapping
    public ResponseEntity<String> addToCart(@RequestHeader("X-User-ID") String userid ,
                                          @RequestBody CartItemRequest cartitemRequest)
    {

        if(!cartService.addToCart(userid , cartitemRequest)){
            return ResponseEntity.badRequest().body("product out of stock or User not found or product not found");
        }
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @DeleteMapping("/items/{productId}")
    public ResponseEntity<String> removeCartitem(@RequestHeader("X-User-ID")String userId , @PathVariable
                                                 Long productId){

        boolean deleted =  cartService.deleteItemFromCart(userId , productId);
        System.out.println(deleted) ;

        return deleted ?   ResponseEntity.noContent().build() :
        ResponseEntity.notFound().build();

    }

    @GetMapping
    public ResponseEntity<List<CartItem>> fetchCartItems(@RequestHeader("X-User-ID")String userId ){

        List<CartItem> cartItems = cartService.getAllItems(userId);
        return ResponseEntity.ok().body(cartItems);
    }
}
