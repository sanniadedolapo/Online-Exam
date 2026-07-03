package com.exam.saas.model;

import jakarta.presistence.*;
import lombok.Data;

@entity
@Data
public class Question{
    @IdGenerateValue(strategy = GenerateType.IDENTITY)
    private long id:

    @column(length = 1000)
    private String QuestionText;
    private String optionA;
    private String optionA;
    private String optionA;
    private String optionA;
    private String correctAnswer;

}