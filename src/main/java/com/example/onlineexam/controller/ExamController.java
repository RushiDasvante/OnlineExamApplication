package com.example.onlineexam.controller;

import com.example.onlineexam.entity.*;
import com.example.onlineexam.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.*;

@Controller
@RequestMapping("/exam")
public class ExamController {

    @Autowired
    private QuestionRepository questionRepo;

    @Autowired
    private ExamResultRepository resultRepo;

    @GetMapping("/start")
    public String startExam(Model model) {
        List<Question> questions = questionRepo.findAll();
        model.addAttribute("questions", questions);
        model.addAttribute("durationSeconds", 600); // 10 mins
        return "exam"; // exam.html
    }
    int correct = 0;

    @PostMapping("/submit")
    @ResponseBody
    public Map<String, Object> submitExam(@RequestBody Map<String, Object> payload,
                                          @AuthenticationPrincipal UserDetails userDetails) {
       // @SuppressWarnings("unchecked")
		Map<String, String> answers = (Map<String, String>) payload.get("answers");
        
        List<Question> questions = questionRepo.findAll(); // get all exam questions
        
        
        int total = questions.size();
        
        for (Question q : questions) {
            String selected = answers.get(String.valueOf(q.getId()));
            if (selected != null) {
                q.getOptions().forEach(opt -> {
                    if (opt.getId().toString().equals(selected) && opt.isCorrect()) {
                        correct+=1;
                    }
                });
            }
        }
        
        int score = correct * 100 / total; // simple percentage
        
        // Save result
        ExamResult result = new ExamResult();
        result.setUsername(userDetails.getUsername());
        result.setTotalQuestions(total);
        result.setCorrectAnswers(correct);
        result.setScore(score);
        result.setSubmittedAt(LocalDateTime.now());
        resultRepo.save(result);
        
        Map<String, Object> resp = new HashMap<>();
        resp.put("score", score);
        resp.put("correctAnswers", correct);
        resp.put("totalQuestions", total);
        return resp;
    }

}
