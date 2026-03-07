package com.example.survey.repository.csv.model;

import com.example.survey.repository.csv.CsvProcessor;
import lombok.NoArgsConstructor;

/**
 * Base class for all CSV-mapped beans used by {@link CsvProcessor}.
 * <p>
 * All domain classes representing a row in a CSV file should extend this class
 * to enable type-safe and generic processing by the CSV processor.
 * This class does not contain any fields or logic, but serves as a common parent
 * for all CSV bean types.
 * </p>
 *
 * <p>
 * Example subclasses: {@link CsvMember}, {@link CsvSurvey}, {@link CsvParticipation}, etc.
 * </p>
 */
@NoArgsConstructor
public class CsvBean {
}
