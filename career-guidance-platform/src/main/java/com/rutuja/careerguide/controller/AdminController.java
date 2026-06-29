package com.rutuja.careerguide.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import com.rutuja.careerguide.entity.User;
import com.rutuja.careerguide.entity.Role;

@Controller
public class AdminController {

    @GetMapping("/admin")
    public String adminDashboard(
            HttpSession session) {

        User user =
                (User) session.getAttribute(
                        "loggedInUser");

        if(user == null ||
                user.getRole() != Role.ADMIN) {

            return "login";
        }

        return "admin-dashboard";
    }
}
