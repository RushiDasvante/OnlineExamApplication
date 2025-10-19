package com.example.onlineexam.dto;

import lombok.*;

import java.util.Map;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class ExamSubmissionDTO {
    // map of questionId -> optionId (selected)
    private Map<Long, Long> answers;

	public Map<Long, Long> getAnswers() {
		return answers;
	}

	public void setAnswers(Map<Long, Long> answers) {
		this.answers = answers;
	}
    
    
    // optional meta like durationUsed, userId can be added
}
