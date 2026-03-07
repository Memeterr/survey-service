package com.example.survey.domain;

import lombok.Value;

@Value
public class Survey {
    String id;
    String name;
    String expectedCompletes;
    String completionPoints;
    String filteredPoints;
}
