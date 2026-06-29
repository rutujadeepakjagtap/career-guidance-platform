package com.rutuja.careerguide.controller;

import com.rutuja.careerguide.entity.User;
import com.rutuja.careerguide.entity.Role;
import com.rutuja.careerguide.service.UserService;
import org.springframework.stereotype.Controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    @ResponseBody
    public List<User> getUsers() {
        return userService.getAllUsers();
    }

    @PostMapping
    @ResponseBody
    public User createUser(@RequestBody User user) {
        return userService.saveUser(user);
    }

    @GetMapping("/admin")
    public String adminDashboard(
            HttpSession session,
            Model model) {

        User user =
                (User) session.getAttribute(
                        "loggedInUser");

        if (user == null ||
                user.getRole() != Role.ADMIN) {

            return "redirect:/login";
        }

        model.addAttribute(
                "users",
                userService.getAllUsers());

        return "admin-dashboard";
    }
}