package com.sumit.ecommerce.Service;

import com.sumit.ecommerce.DTO.OrderDTO;
import com.sumit.ecommerce.DTO.OrderItemDTO;
import com.sumit.ecommerce.Model.OrderItems;
import com.sumit.ecommerce.Model.Orders;
import com.sumit.ecommerce.Model.Product;
import com.sumit.ecommerce.Model.User;
import com.sumit.ecommerce.Repo.OrderRepo;
import com.sumit.ecommerce.Repo.ProductRepo;
import com.sumit.ecommerce.Repo.UserRepo;
import org.hibernate.query.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class OrderService {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private ProductRepo productRepo;

    @Autowired
    private OrderRepo orderRepo;
    private List<OrderItemDTO> OrderItems;

    public OrderDTO placeOrder(Long userId, Map<Long, Integer> productQuantities, double totalAmount) {
        User user= userRepo.findById(userId).orElseThrow(() -> new RuntimeException("user not found"));


        Orders order = new Orders();
        order.setUser(user);
        order.setOrderDate(new Date());
        order.setStatus("pending");
        order.setTotalAmount(totalAmount);

        List<OrderItems> orderItems= new ArrayList<>();
        List<OrderItemDTO> orderItemDTOS = new ArrayList<>();

        for(Map.Entry<Long, Integer> entry:productQuantities.entrySet()){
            Product product=productRepo.findById(entry.getKey()).orElseThrow(()->new RuntimeException("Product not found"));
            OrderItems orderItem = new OrderItems();
            orderItem.setOrders(order);
            orderItem.setProduct(product);
            orderItem.setQuantity(entry.getValue());
            orderItems.add(orderItem);

            orderItemDTOS.add(new OrderItemDTO(product.getName(), product.getPrice(),entry.getValue()));
        }

        order.setOrderItems(orderItems);
        Orders saveOrder = orderRepo.save(order);

        return new OrderDTO(saveOrder.getId(),saveOrder.getTotalAmount(),
                saveOrder.getStatus(),saveOrder.getOrderDate(),orderItemDTOS);
    }

    public List<OrderDTO> getAllOrders() {
        List<Orders> orders = orderRepo.findAllOrdersWithUsers();
        return orders.stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    public OrderDTO convertToDTO(Orders orders) {
        List<OrderItemDTO> orderItems = orders.getOrderItems().stream()
                .map(item -> new OrderItemDTO(
                        item.getProduct().getName(),
                        item.getProduct().getPrice(),
                        item.getQuantity())).collect(Collectors.toList());
        return new OrderDTO(
                orders.getId(),
                orders.getTotalAmount(),
                orders.getStatus(),
                orders.getOrderDate(),
                orders.getUser()!=null ? orders.getUser().getName():"unknown",
                orders.getUser()!=null ? orders.getUser().getEmail():"unknown",
                OrderItems
        );
    }

    public List<OrderDTO> getOrderByUser(Long userId) {
        Optional<User> userOp = userRepo.findById(userId);
        if(userOp.isEmpty()){
            throw new RuntimeException("user not found");
        }
        User user = userOp.get();
        List<Orders> ordersList = orderRepo.findByUser(user);
        return ordersList.stream().map(this :: convertToDTO).collect(Collectors.toList());

    }
}
