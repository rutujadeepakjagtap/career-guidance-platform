package com.rutuja.careerguide;

import com.rutuja.careerguide.entity.Role;
import com.rutuja.careerguide.entity.User;
import com.rutuja.careerguide.service.UserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final UserService userService;

    public DataSeeder(UserService userService) {
        this.userService = userService;
    }

    @Override
    public void run(String... args) throws Exception {
        if (!userService.emailExists("admin@admin.com")) {
            User admin = new User();
            admin.setFullName("System Administrator");
            admin.setEmail("admin@admin.com");
            admin.setPassword("admin123");
            admin.setRole(Role.ADMIN);
            userService.saveUser(admin);
            System.out.println("Default admin user created: admin@admin.com / admin123");
        }
    }
}
