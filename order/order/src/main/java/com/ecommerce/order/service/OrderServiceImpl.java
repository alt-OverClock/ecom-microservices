package com.ecommerce.order.service;


import com.ecommerce.order.dto.OrderItemDTO;
import com.ecommerce.order.dto.OrderResponse;
import com.ecommerce.order.models.CartItem;
import com.ecommerce.order.models.Order;
import com.ecommerce.order.models.OrderItem;
import com.ecommerce.order.models.OrderStatus;
import com.ecommerce.order.respository.OrderRespository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;


@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    private final CartService cartService ;

    private final OrderRespository orderRespository ;
    @Override
    public Optional<OrderResponse> createOrder(String userId) {
        //validate cart items
        List<CartItem> cartitems = cartService.getAllItems(userId);
        if(cartitems.isEmpty()){
            return Optional.empty();
        }
        //validate for user

        if(userId.isEmpty()){
            return Optional.empty() ;
        }
        //Users user = userOpt.get();
        //calculate price
        BigDecimal totalprice  = cartitems.stream().
                map(CartItem::getPrice).reduce(BigDecimal.ZERO , BigDecimal::add);
        // create order
        Order order = new Order() ;
        order.setUserID(userId);
        order.setStatus(OrderStatus.CONFIRMED);
        order.setTotalamount(totalprice);
       List<OrderItem> orderItems = cartitems.stream().map(
                item -> new OrderItem(
                        null,
                        item.getProductID(),
                        item.getQuantity(),
                        item.getPrice(),
                        order
                )
        ).toList();
       order.setOrderItem(orderItems);
       Order savedOrder = orderRespository.save(order);
        //clear cart
        cartService.clearCart(userId);
        return Optional.of(mapToOrderResponse(savedOrder));

    }
    private OrderResponse mapToOrderResponse(Order order){
        return new OrderResponse(
                        order.getOrder_id(),
                        order.getTotalamount(),
                order.getOrderItem().stream().map(
                                orderitem-> new OrderItemDTO(
                                        orderitem.getId(),
                                        Long.valueOf(orderitem.getProductID()),
                                        orderitem.getQuantity(),
                                        orderitem.getPrice()
                                )).toList(),
                order.getStatus(),
                        order.getCreatedAt(),
                        order.getUpdatedAt()
                );

    }
}
