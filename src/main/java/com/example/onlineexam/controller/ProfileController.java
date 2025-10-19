package com.example.onlineexam.controller;

import com.example.onlineexam.entity.User;
import com.example.onlineexam.entity.ExamResult;
import com.example.onlineexam.repository.ExamResultRepository;
import com.example.onlineexam.service.UserService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class ProfileController {

    private final UserService userService;
    private final ExamResultRepository resultRepo;

    public ProfileController(UserService userService, ExamResultRepository resultRepo) {
        this.userService = userService;
        this.resultRepo = resultRepo;
    }

    @GetMapping("/profile")
    public String profile(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        User user = userService.findByUsername(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<ExamResult> results = resultRepo.findByUsernameOrderBySubmittedAtDesc(user.getUsername());

        model.addAttribute("user", user);
        model.addAttribute("results", results);

        return "profile";
    }

    @PostMapping("/profile")
    public String updateProfile(User updatedUser, @AuthenticationPrincipal UserDetails userDetails) {
        User user = userService.findByUsername(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setFullName(updatedUser.getFullName());
        user.setEmail(updatedUser.getEmail());
        user.setContact(updatedUser.getContact());

        userService.updateProfile(user);

        return "redirect:/profile?success";
    }
}
