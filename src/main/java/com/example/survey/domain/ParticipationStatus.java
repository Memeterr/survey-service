package com.example.survey.domain;

import java.util.Arrays;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public enum ParticipationStatus {
    NOT_ASKED("1"),
    REJECTED("2"),
    FILTERED("3"),
    COMPLETED("4");

    private final String id;

    public static ParticipationStatus of(String id) {
        return Arrays.stream(values())
            .filter(status -> status.id.equals(id))
            .findFirst()
            .orElseThrow();
    }

}
