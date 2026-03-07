package com.example.survey.repository.csv.mapper;

import com.example.survey.domain.Member;
import com.example.survey.domain.Survey;
import com.example.survey.repository.csv.model.CsvMember;
import com.example.survey.repository.csv.model.CsvSurvey;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

/**
 * MapStruct mapper interface for converting CSV bean objects to their corresponding domain objects.
 * <p>
 * This interface defines mapping methods for transforming CSV representations (e.g., {@link CsvMember}, {@link CsvSurvey})
 * into their respective domain models ({@link Member}, {@link Survey}).
 * </p>
 *
 * <p>
 * The singleton instance {@code INSTANCE} can be used to perform mappings without explicit dependency injection.
 * </p>
 *
 * <p>
 * Example usage:
 * <pre>
 *     Member member = CsvMapper.INSTANCE.toDomain(csvMember);
 *     Survey survey = CsvMapper.INSTANCE.toDomain(csvSurvey);
 * </pre>
 * </p>
 */
@Mapper
public interface CsvMapper {

    CsvMapper INSTANCE = Mappers.getMapper(CsvMapper.class);

    Member toDomain(CsvMember csvMember);
    Survey toDomain(CsvSurvey csvSurvey);

}
