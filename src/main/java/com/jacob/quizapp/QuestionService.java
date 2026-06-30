package com.jacob.quizapp;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class QuestionService {

    @Autowired
    private QuestionRepository questionRepository;

    public List<Question> getAllQuestions() {
        return questionRepository.findAll();
    }
    // Add this right below your getAllQuestions() method
public Question addQuestion(Question question) {
    // The repository handles the SQL INSERT command automatically!
    return questionRepository.save(question); 
}
public Question updateQuestion(Question question) {
    return questionRepository.save(question);
}
// We use the ID to find and delete the specific row in the database
public String deleteQuestion(Long id) {
    questionRepository.deleteById(id);
    return "Question deleted successfully";
}

    // You can add more methods here later, like fetching random questions
}
