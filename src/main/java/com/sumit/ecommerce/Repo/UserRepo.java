package com.sumit.ecommerce.Repo;

import com.sumit.ecommerce.Model.Orders;
import com.sumit.ecommerce.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<User,Long> {
    public User findByEmail(String email);
}
