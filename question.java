package com.example.demo1;

import java.util.List;

public class question {
    private final String imageFile;
    private final String correctAnswer;
    private final List<String> options;

    public question(String imageFile, String correctAnswer, List<String> options) {
        this.imageFile = imageFile;
        this.correctAnswer = correctAnswer;
        this.options = options;
    }

    public String getImageFile() { return imageFile; }
    public String getCorrectAnswer() { return correctAnswer; }
    public List<String> getOptions() { return options; }
}
