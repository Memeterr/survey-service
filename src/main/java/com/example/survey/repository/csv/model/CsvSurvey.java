package com.example.survey.repository.csv.model;

import com.opencsv.bean.CsvBindByName;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class CsvSurvey extends CsvBean {
    @CsvBindByName(column = "Survey Id")
    String id;
    @CsvBindByName(column = "Name")
    String name;
    @CsvBindByName(column = "Expected completes")
    String expectedCompletes;
    @CsvBindByName(column = "Completion points")
    String completionPoints;
    @CsvBindByName(column = "Filtered points")
    String filteredPoints;
}
