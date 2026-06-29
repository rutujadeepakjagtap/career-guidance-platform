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
import com.rutuja.careerguide.entity.Role;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;
import java.util.List;
import jakarta.servlet.http.HttpSession;
import java.util.List;
import java.util.ArrayList;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.rutuja.careerguide.service.QuestionService;
import com.rutuja.careerguide.entity.Question;
import java.util.List;


@Controller
public class HomeController {
    private final UserService userService;
    private final QuizResultService quizResultService;
    private final PasswordEncoder passwordEncoder;
    public HomeController(
            UserService userService,
            QuizResultService quizResultService,
            PasswordEncoder passwordEncoder) {

        this.userService = userService;
        this.quizResultService = quizResultService;
        this.passwordEncoder = passwordEncoder;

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
            @Valid User user,
            BindingResult result) {

        if (result.hasErrors()) {

            return result.getAllErrors()
                    .get(0)
                    .getDefaultMessage();
        }

        if (userService.emailExists(user.getEmail())) {

            return "Email already registered!";
        }

        user.setRole(Role.STUDENT);

        userService.saveUser(user);

        return "Registration Successful!";
    }

    @PostMapping("/loginUser")
    public String loginUser(
            @RequestParam String email,
            @RequestParam String password,
            HttpSession session,
            Model model) {

        User user = userService.login(email, password);

        if (user != null) {

            session.setAttribute(
                    "loggedInUser",
                    user
            );

            model.addAttribute(
                    "name",
                    user.getFullName());

            var results =
                    quizResultService.getResultsByUserId(
                            user.getId());

            model.addAttribute(
                    "totalQuizzes",
                    results.size());

            if (!results.isEmpty()) {

                QuizResult latest =
                        results.get(results.size() - 1);

                model.addAttribute(
                        "latestScore",
                        latest.getAptitudeScore());

                model.addAttribute(
                        "career",
                        latest.getRecommendedCareer());
            }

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
            @RequestParam String answer,
            HttpSession session) {

        int score = 0;
        User user =
                (User) session.getAttribute(
                        "loggedInUser"
                );

        if(user == null) {
            return "Please Login First";
        }

        if(answer.equals("12")) {
            score = 10;
        }

        QuizResult result = new QuizResult();

        result.setStudentName(
                user.getFullName()
        );
        result.setUser(user);

        result.setAptitudeScore(score);

        result.setRecommendedCareer(
                score >= 10 ?
                        "Software Engineer" :
                        "Needs Improvement");

        quizResultService.saveResult(result);

        return "Quiz Submitted! Score = " + score;
    }
    @GetMapping("/myResults")
    @ResponseBody
    public List<QuizResult> myResults(
            HttpSession session) {

        User user =
                (User) session.getAttribute(
                        "loggedInUser"
                );

        if(user == null) {
            return new ArrayList<>();
        }

        return quizResultService
                .getResultsByStudentName(
                        user.getFullName()
                );
    }

    @GetMapping("/dashboardData")
    @ResponseBody
    public List<QuizResult> dashboardData() {

        return quizResultService
                .getResultsByStudentName("Rutuja");
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {

        session.invalidate();

        return "redirect:/login";
    }

}