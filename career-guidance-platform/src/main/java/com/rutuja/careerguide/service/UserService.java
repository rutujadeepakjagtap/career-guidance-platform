package com.rutuja.careerguide.service;

import com.rutuja.careerguide.entity.User;
import com.rutuja.careerguide.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User saveUser(User user) {
        return userRepository.save(user);
    }
    public boolean emailExists(String email) {
        return userRepository.existsByEmail(email);
    }
    public User login(String email, String password) {

        User user = userRepository
                .findByEmail(email)
                .orElse(null);

        if (user != null &&
                user.getPassword().equals(password)) {

            return user;
        }

        return null;
    }
}