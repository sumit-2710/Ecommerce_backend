package com.sumit.ecommerce.Controller;

import com.sumit.ecommerce.DTO.OrderDTO;
import com.sumit.ecommerce.Model.OrderItems;
import com.sumit.ecommerce.Model.OrderRequest;
import com.sumit.ecommerce.Service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@CrossOrigin("*")
public class orderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/place/{userId}")
    private OrderDTO placeorder(@PathVariable Long userId ,@RequestBody OrderRequest orderRequest){
        return orderService.placeOrder(userId,orderRequest.
                getProductQuantities(),orderRequest.getTotalAmount());
    }
    @GetMapping("/all-orders")
    public List<OrderDTO> getAllOrders(){
        return orderService.getAllOrders();
    }
    @GetMapping("/user/{userId}")
    public List<OrderDTO> getOrderByUser(@PathVariable Long userId){
        return orderService.getOrderByUser(userId);
    }
}
