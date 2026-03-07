package com.example.survey.repository;

import static java.util.List.copyOf;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import com.example.survey.domain.Member;
import com.example.survey.domain.Participation;
import com.example.survey.domain.ParticipationStatus;
import com.example.survey.domain.Survey;
import com.example.survey.repository.csv.CsvProcessor;
import com.example.survey.repository.csv.CsvResourceProvider;
import com.example.survey.repository.csv.mapper.CsvMapper;
import com.example.survey.repository.csv.model.CsvMember;
import com.example.survey.repository.csv.model.CsvParticipation;
import com.example.survey.repository.csv.model.CsvSurvey;
import jakarta.annotation.PostConstruct;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * Provides access to survey-related data loaded from CSV files and stored in memory.
 * <p>
 * This implementation loads and parses CSV resources for members, surveys, and participations
 * at application startup, and exposes them as unmodifiable lists for fast, in-memory access.
 * Participations are mapped to their corresponding {@link Member} and {@link Survey} domain objects.
 * </p>
 *
 * <p>
 * The data is loaded once during initialization and is not updated at runtime.
 * </p>
 */
@Component
@RequiredArgsConstructor
public class InMemoryDataProvider implements DataProvider {

    private final CsvResourceProvider csvResourceProvider;
    private final CsvProcessor csvProcessor;

    @Getter
    private List<Member> members;
    @Getter
    private List<Survey> surveys;
    @Getter
    private List<Participation> participations;

    @PostConstruct
    public void init() throws IOException {
        this.members = copyOf(
            csvProcessor.processWithMapper(csvResourceProvider.getMembersCsv(), CsvMember.class, CsvMapper.INSTANCE::toDomain));
        this.surveys = copyOf(
            csvProcessor.processWithMapper(csvResourceProvider.getSurveysCsv(), CsvSurvey.class, CsvMapper.INSTANCE::toDomain));

        Map<String, Member> memberById = members.stream()
            .collect(Collectors.toMap(Member::getId, Function.identity()));
        Map<String, Survey> surveyById = surveys.stream()
            .collect(Collectors.toMap(Survey::getId, Function.identity()));
        this.participations = csvProcessor.process(csvResourceProvider.getParticipationCsv(), CsvParticipation.class)
            .stream()
            .map(csvParticipation -> Participation.builder()
                .member(memberById.get(csvParticipation.getMemberId()))
                .survey(surveyById.get(csvParticipation.getSurveyId()))
                .status(ParticipationStatus.of(csvParticipation.getStatus()))
                .length(csvParticipation.getLength())
                .build())
            .toList();
    }

}
