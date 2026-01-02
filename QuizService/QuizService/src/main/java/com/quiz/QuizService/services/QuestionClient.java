package com.quiz.QuizService.services;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import com.quiz.QuizService.entities.Question;

import java.util.List;

@FeignClient(name = "QUESTION-SERVICE")
public interface QuestionClient {

//

    @GetMapping("/question/quiz/{quizId}")
    List<Question> getQuestionOfQuiz(@PathVariable Long quizId);
}