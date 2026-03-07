package com.example.survey.domain;

import lombok.Value;

@Value
public class SurveyStatistics {
    String surveyId;
    String surveyName;
    long completes;
    long filtered;
    long rejected;
    double averageLength;
}
