package com.example.survey.domain;

import lombok.Value;

@Value
public class Member {
    String id;
    String name;
    String email;
    boolean active;
}
