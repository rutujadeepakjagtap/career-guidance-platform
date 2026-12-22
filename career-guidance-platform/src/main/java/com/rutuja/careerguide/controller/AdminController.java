package com.rutuja.careerguide.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;

import com.rutuja.careerguide.entity.User;
import com.rutuja.careerguide.entity.Role;
import com.rutuja.careerguide.service.UserService;
import com.rutuja.careerguide.dto.response.UserResponse;
import java.util.List;

@Controller
public class AdminController {

    private final UserService userService;

    public AdminController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/admin")
    public String adminDashboard(HttpSession session, Model model) {

        User user = (User) session.getAttribute("loggedInUser");

        if(user == null || user.getRole() != Role.ADMIN) {
            return "redirect:/login";
        }

        List<UserResponse> users = userService.getAllUsers();
        model.addAttribute("users", users);

        return "admin-dashboard";
    }
}
