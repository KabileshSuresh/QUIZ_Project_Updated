package com.crio.xquiz;
import java.util.*;

public class Quiz {
    private String quizName;
    private List<Question> questions;
    private int finalScore;

    // Constructor
    public Quiz(String quizName) {
        if (quizName == null || quizName.isEmpty()) {
            System.out.println("Quiz Name cannot be null or empty!");
        } else {
            this.quizName = quizName;
            this.questions = new ArrayList<>();
            this.finalScore = 0;
        }
    }

    // Getter for quizName
    public String getQuizName() {
        return this.quizName;
    }

    // Getter for questions
    public List<Question> getQuestions() {
        return this.questions;
    }

    // Getter for finalScore
    public int getFinalScore() {
        return this.finalScore;
    }

    // Method to add a question
    public void addQuestion(Question question) {
        if (question == null) {
            System.out.println("Question cannot be null!");
        } else {
            this.questions.add(question);
        }
    }

    // Method to reveal the answer key
    public void revealAnswerKey() {
        for (int i = 0; i < questions.size(); i++) {
            System.out.println("Question no. " + (i + 1) + " : " + questions.get(i).getQuestionText() +
                               "\nAnswer no. " + (i + 1) + " : " + questions.get(i).getAnswer());
        }
    }

    // Method to attempt the quiz (already provided)
    public void attemptQuiz() {
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < questions.size(); ++i) {
            questions.get(i).display();
            int opt = sc.nextInt();
            if (opt < 1 || opt > questions.get(i).getChoices().size()) {
                System.out.println("Please choose a number between 1 and " + questions.get(i).getChoices().size());
                i--;
            } else if (questions.get(i).checkAnswer(questions.get(i).getChoices().get(opt - 1))) {
                finalScore++;
            }
        }
        sc.close();
    }
}