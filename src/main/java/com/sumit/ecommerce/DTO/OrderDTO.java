package com.sumit.ecommerce.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;
import java.util.List;


@Setter
@Getter
public class OrderDTO {

    private Long id;
    private double totalAmount;
    private String status;

    private Date orderDate;

    private String userName;

    private String email;

    protected List<OrderItemDTO> orderItemDTOS;

    public OrderDTO( Long id, double totalAmount, String status, Date orderDate,List<OrderItemDTO> orderItemDTOS) {

        this.id = id;
        this.totalAmount = totalAmount;
        this.status = status;
        this.orderDate = orderDate;
        this.orderItemDTOS = orderItemDTOS;
    }

    public OrderDTO(Long id, double totalAmount, String status, Date orderDate, String s, String s1, List<OrderItemDTO> orderItems) {
    }
}
