package com.example.survey.repository.csv.model;

import com.opencsv.bean.CsvBindByName;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class CsvMember extends CsvBean {
    @CsvBindByName(column = "Member Id")
    String id;
    @CsvBindByName(column = "Full name")
    String name;
    @CsvBindByName(column = "E-mail address")
    String email;
    @CsvBindByName(column = "Is Active")
    boolean active;
}
