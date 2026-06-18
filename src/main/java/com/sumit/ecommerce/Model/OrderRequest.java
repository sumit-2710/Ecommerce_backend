package com.sumit.ecommerce.Model;

import lombok.Getter;
import lombok.Setter;

import java.util.Map;

@Setter
@Getter
public class OrderRequest {


    //key-product id
    //value - quantity

    private Map<Long,Integer> productQuantities;

    private double totalAmount;
}
