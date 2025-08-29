package com.wipro.worknest.service;

import com.wipro.worknest.dao.UserDAO;
import com.wipro.worknest.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service 
public class UserService {

    @Autowired
    private UserDAO userDAO;

    /**
     * Checks if the provided email and password are valid.
     * @param email The user's email.
     * @param password The user's password.
     * @return The User object if login is successful, otherwise null.
     */
    public User checkLogin(String email, String password) {
        User user = userDAO.findByEmail(email);
        
         
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        
        return null;
    }
}