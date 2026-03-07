package com.example.survey.domain;

import lombok.Builder;
import lombok.Value;

@Value
@Builder(toBuilder = true)
public class Participation {
    Member member;
    Survey survey;
    ParticipationStatus status;
    int length;
}
