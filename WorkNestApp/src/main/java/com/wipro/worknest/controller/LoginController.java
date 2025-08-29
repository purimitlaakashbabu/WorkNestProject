package com.wipro.worknest.controller;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.wipro.worknest.model.User;
import com.wipro.worknest.service.UserService;

@Controller
public class LoginController {

    @Autowired
    private UserService userService;

    
    @GetMapping("/")
    public String showLoginPage() {
        return "login"; 
    }

   
    @PostMapping("/login")
    public String handleLogin(@RequestParam String email, 
                              @RequestParam String password, 
                              HttpSession session, 
                              Model model) {
        
        User user = userService.checkLogin(email, password);

        if (user != null) {
            
            session.setAttribute("loggedInUser", user);
            
            
            if ("ROLE_ADMIN".equals(user.getRole())) {
                return "redirect:/admin/dashboard";
            } else {
                return "redirect:/user/dashboard";
            }
        } else {
           
            model.addAttribute("error", "Invalid email or password.");
            return "login";
        }
    }
         
}