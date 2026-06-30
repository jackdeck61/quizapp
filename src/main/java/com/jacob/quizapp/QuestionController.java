package com.jacob.quizapp;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/questions")
@CrossOrigin(origins = "*")
public class QuestionController {

    @Autowired
    private QuestionService questionService;

    // A GET request to http://localhost:8080/api/questions will trigger this
    @GetMapping("/all")
    public List<Question> getAllQuestions() {
        return questionService.getAllQuestions();
    }
    // Add this right below your @GetMapping("/all") method
@PostMapping("/add")
public Question addQuestion(@RequestBody Question question) {
    return questionService.addQuestion(question);
}
@PutMapping("/update")
public Question updateQuestion(@RequestBody Question question) {
    return questionService.updateQuestion(question);
}
// Notice the {id} in the URL path. This is a Path Variable!
@DeleteMapping("/delete/{id}")
public String deleteQuestion(@PathVariable Long id) {
    return questionService.deleteQuestion(id);
}
}
