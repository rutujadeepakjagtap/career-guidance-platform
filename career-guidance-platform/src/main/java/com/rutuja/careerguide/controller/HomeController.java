package com.rutuja.careerguide.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import com.rutuja.careerguide.service.UserService;
import com.rutuja.careerguide.entity.User;
import org.springframework.ui.Model;
import com.rutuja.careerguide.entity.User;
import com.rutuja.careerguide.entity.QuizResult;
import com.rutuja.careerguide.service.QuizResultService;


@Controller
public class HomeController {
    private final UserService userService;
    private final QuizResultService quizResultService;
    public HomeController(
            UserService userService,
            QuizResultService quizResultService) {

        this.userService = userService;
        this.quizResultService = quizResultService;
    }

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/register")
    public String register() {
        return "register";
    }
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @PostMapping("/registerUser")
    @ResponseBody
    public String registerUser(
            @RequestParam String fullName,
            @RequestParam String email,
            @RequestParam String password) {

        if(userService.emailExists(email)) {
            return "Email already registered!";
        }

        User user = User.builder()
                .fullName(fullName)
                .email(email)
                .password(password)
                .role("STUDENT")
                .build();

        userService.saveUser(user);

        return "Registration Successful!";
    }
    @PostMapping("/loginUser")
    public String loginUser(
            @RequestParam String email,
            @RequestParam String password,
            Model model) {

        User user = userService.login(email, password);

        if (user != null) {

            model.addAttribute("name", user.getFullName());

            return "dashboard";
        }

        return "login";
    }
    @GetMapping("/quiz")
    public String quiz() {
        return "quiz";
    }
    @PostMapping("/submitQuiz")
    @ResponseBody
    public String submitQuiz(
            @RequestParam String answer) {

        int score = 0;

        if(answer.equals("12")) {
            score = 10;
        }

        QuizResult result = new QuizResult();

        result.setStudentName("Rutuja");

        result.setAptitudeScore(score);

        result.setRecommendedCareer(
                score >= 10 ?
                        "Software Engineer" :
                        "Needs Improvement");

        quizResultService.saveResult(result);

        return "Quiz Submitted! Score = " + score;
    }
}