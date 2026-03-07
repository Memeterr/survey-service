package com.example.survey.repository.csv;

import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.util.List;
import java.util.function.Function;

import com.example.survey.repository.csv.model.CsvBean;
import com.opencsv.bean.CsvToBeanBuilder;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

/**
 * Component responsible for reading and processing CSV files into domain objects.
 * <p>
 * This processor uses OpenCSV to parse CSV files and map each row to a corresponding
 * {@link CsvBean} subclass. It supports both direct mapping to CSV bean types and
 * transformation to domain objects using a provided mapper function.
 * </p>
 *
 * <p>
 * Typical usage involves providing a {@link org.springframework.core.io.Resource} pointing to the CSV file,
 * the class type of the CSV bean, and optionally a mapping function to convert CSV beans to domain objects.
 * </p>
 *
 * <p>
 * Example:
 * <pre>
 *     List&lt;Member&gt; members = csvProcessor.processWithMapper(
 *         resource, CsvMember.class, csvMemberMapper::toDomainMember);
 * </pre>
 * </p>
 */
@Component
public class CsvProcessor {

    public <T extends CsvBean, R> List<R> processWithMapper(
        Resource resource, Class<T> csvClass, Function<T, R> mapper) throws IOException
    {
        List<T> processedCsvElements;
        try (Reader reader = Files.newBufferedReader(resource.getFilePath())) {
            processedCsvElements = new CsvToBeanBuilder<T>(reader)
                .withType(csvClass)
                .build()
                .parse();
        }
        return processedCsvElements.stream()
            .map(mapper)
            .toList();
    }

    public <T extends CsvBean> List<T> process(Resource resource, Class<T> csvClass) throws IOException {
        List<T> processedCsvElements;
        try (Reader reader = Files.newBufferedReader(resource.getFilePath())) {
            processedCsvElements = new CsvToBeanBuilder<T>(reader)
                .withType(csvClass)
                .build()
                .parse();
        }
        return processedCsvElements;
    }

}
