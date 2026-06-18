package com.sumit.ecommerce.Repo;

import com.sumit.ecommerce.Model.Orders;
import com.sumit.ecommerce.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepo extends JpaRepository<Orders, Long> {
    @Query("Select o from Orders o join FETCH o.user ")
    List<Orders> findAllOrdersWithUsers();

    List<Orders>findByUser(User user);
}


