package com.example.survey.repository.csv.model;

import com.opencsv.bean.CsvBindByName;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class CsvParticipation extends CsvBean {
    @CsvBindByName(column = "Member Id")
    String memberId;
    @CsvBindByName(column = "Survey Id")
    String surveyId;
    @CsvBindByName(column = "Status")
    String status;
    @CsvBindByName(column = "Length")
    int length;
}
