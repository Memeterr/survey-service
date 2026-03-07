package com.example.survey.repository.csv;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

/**
 * Provides access to CSV file resources required by the application.
 * <p>
 * This component loads and exposes references to the CSV files containing
 * members, surveys, statuses, and participation data from the classpath.
 * These resources can be injected and used by other components or services
 * for reading and processing CSV data.
 * </p>
 *
 * <p>
 * Example usage:
 * <pre>
 *     Resource membersCsv = csvResourceProvider.getMembersCsv();
 *     Resource surveysCsv = csvResourceProvider.getSurveysCsv();
 * </pre>
 * </p>
 */
@Component
@Getter
public class CsvResourceProvider {

    @Value("classpath:data/OO - 2 - Members.csv")
    private Resource membersCsv;

    @Value("classpath:data/OO - 2 - Surveys.csv")
    private Resource surveysCsv;

    @Value("classpath:data/OO - 2 - Statuses.csv")
    private Resource statusesCsv;

    @Value("classpath:data/OO - 2 - Participation.csv")
    private Resource participationCsv;

}
