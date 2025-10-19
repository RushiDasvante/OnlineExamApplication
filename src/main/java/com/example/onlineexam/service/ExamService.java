package com.example.onlineexam.service;

import com.example.onlineexam.entity.Question;
import com.example.onlineexam.repository.QuestionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExamService {
    private final QuestionRepository questionRepo;

    public ExamService(QuestionRepository questionRepo) {
        this.questionRepo = questionRepo;
    }

    public List<Question> getAllQuestions() {
        return questionRepo.findAll();
    }

    // Score calculation - submission contains map questionId -> optionId
    public ExamResult gradeExam(java.util.Map<Long, Long> answers) {
        int total = 0;
        int correct = 0;
        for (Question q : questionRepo.findAll()) {
            total++;
            Long selectedOptionId = answers.get(q.getId());
            boolean ok = false;
            if (selectedOptionId != null) {
                for (var opt : q.getOptions()) {
                    if (opt.getId().equals(selectedOptionId) && opt.isCorrect()) {
                        ok = true;
                        break;
                    }
                }
            }
            if (ok) correct++;
        }
        return new ExamResult(total, correct, correct); // marks per correct =1
    }

    public static class ExamResult { 
        public final int totalQuestions;
        public final int correctAnswers;
        public final int score;
        public ExamResult(int totalQuestions, int correctAnswers, int score) {
            this.totalQuestions = totalQuestions;
            this.correctAnswers = correctAnswers;
            this.score = score;
        }
    }
}
