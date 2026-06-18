package com.sumit.ecommerce.Service;

import com.sumit.ecommerce.Model.User;
import com.sumit.ecommerce.Repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;

    public User RegisterUser(User user){
        try{
            System.out.println("user added to database");
            return userRepo.save(user);
        }
        catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }

    public User loginUser(String email, String password) {
        //check user in there or not
        User user= userRepo.findByEmail(email);
        if(user != null && user.getEmail().equals(password)){
            return user;
        }
        return null; //invalid
    }


    public List<User> getAllUsers() {
        return userRepo.findAll();
    }
}
