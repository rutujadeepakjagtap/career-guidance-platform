package com.rutuja.careerguide.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import com.rutuja.careerguide.service.UserService;
import com.rutuja.careerguide.entity.User;
import org.springframework.ui.Model;
import com.rutuja.careerguide.entity.QuizResult;
import com.rutuja.careerguide.service.QuizResultService;
import com.rutuja.careerguide.entity.Role;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;
import java.util.List;
import jakarta.servlet.http.HttpSession;
import java.util.ArrayList;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.rutuja.careerguide.service.QuestionService;
import com.rutuja.careerguide.entity.Question;
import com.rutuja.careerguide.entity.Career;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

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
    public String registerUser(
            @Valid User user,
            BindingResult result,
            RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            redirectAttributes.addFlashAttribute("error", result.getAllErrors().get(0).getDefaultMessage());
            return "redirect:/register";
        }

        if (userService.emailExists(user.getEmail())) {
            redirectAttributes.addFlashAttribute("error", "Email already registered!");
            return "redirect:/register";
        }

        user.setRole(Role.STUDENT);
        userService.saveUser(user);

        redirectAttributes.addFlashAttribute("success", "Registration Successful! Please login.");
        return "redirect:/login";
    }

    @PostMapping("/loginUser")
    public String loginUser(
            @RequestParam String email,
            @RequestParam String password,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        try {
            User user = userService.login(email, password);
            session.setAttribute("loggedInUser", user);

            if (user.getRole() == Role.ADMIN) {
                return "redirect:/admin";
            }
            return "redirect:/dashboard";

        } catch (com.rutuja.careerguide.exception.ResourceNotFoundException e) {
            redirectAttributes.addFlashAttribute("error", "Invalid email or password");
            return "redirect:/login";
        }
    }

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        User user = (User) session.getAttribute("loggedInUser");
        if (user == null) {
            return "redirect:/login";
        }

        model.addAttribute("name", user.getFullName());
        var results = quizResultService.getResultsByUserId(user.getId());
        model.addAttribute("totalQuizzes", results.size());

        if (!results.isEmpty()) {
            QuizResult latest = results.get(results.size() - 1);
            model.addAttribute("latestScore", latest.getAptitudeScore());
            model.addAttribute("career", latest.getCareer().getCareerName());
        } else {
            model.addAttribute("latestScore", 0);
            model.addAttribute("career", "Not Available");
        }

        return "dashboard";
    }

    @GetMapping("/quiz")
    public String quiz(HttpSession session) {
        if (session.getAttribute("loggedInUser") == null) {
            return "redirect:/login";
        }
        return "quiz";
    }

    @PostMapping("/submitQuiz")
    public String submitQuiz(
            @RequestParam String answer,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        int score = 0;
        User user = (User) session.getAttribute("loggedInUser");

        if(user == null) {
            redirectAttributes.addFlashAttribute("error", "Please Login First");
            return "redirect:/login";
        }

        if(answer.equals("12")) {
            score = 10;
        }

        QuizResult result = new QuizResult();
        result.setStudentName(user.getFullName());
        result.setUser(user);
        result.setAptitudeScore(score);

        Career career = new Career();
        career.setCareerName(score >= 10 ? "Software Engineer" : "Needs Improvement");
        result.setCareer(career);

        quizResultService.saveResult(result);

        redirectAttributes.addFlashAttribute("success", "Quiz Submitted! Your score is " + score);
        return "redirect:/dashboard";
    }

    @GetMapping("/myResults")
    @ResponseBody
    public List<QuizResult> myResults(HttpSession session) {
        User user = (User) session.getAttribute("loggedInUser");
        if(user == null) {
            return new ArrayList<>();
        }
        return quizResultService.getResultsByStudentName(user.getFullName());
    }

    @GetMapping("/dashboardData")
    @ResponseBody
    public List<QuizResult> dashboardData() {
        return quizResultService.getResultsByStudentName("Rutuja");
    }

    @GetMapping("/logout")
    public String logout(HttpSession session, RedirectAttributes redirectAttributes) {
        session.invalidate();
        redirectAttributes.addFlashAttribute("success", "Successfully logged out");
        return "redirect:/login";
    }
}