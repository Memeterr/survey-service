package com.example.survey.service;

import static com.example.survey.domain.ParticipationStatus.COMPLETED;
import static com.example.survey.domain.ParticipationStatus.FILTERED;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import com.example.survey.domain.Member;
import com.example.survey.domain.Participation;
import com.example.survey.domain.ParticipationStatus;
import com.example.survey.domain.Survey;
import com.example.survey.domain.SurveyPoints;
import com.example.survey.domain.SurveyStatistics;
import com.example.survey.repository.DataProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DefaultSurveyService implements SurveyService {

    private final DataProvider dataProvider;

    @Override
    public List<Member> getMembersByCompletedSurveys(String surveyId) {
        return dataProvider.getParticipations().stream()
            .filter(p -> p.getSurvey().getId().equals(surveyId))
            .filter(p -> p.getStatus() == COMPLETED)
            .map(Participation::getMember)
            .distinct()
            .toList();
    }

    @Override
    public List<Survey> getCompletedSurveysByMember(String memberId) {
        return dataProvider.getParticipations().stream()
            .filter(p -> p.getMember().getId().equals(memberId))
            .filter(p -> p.getStatus() == COMPLETED)
            .map(Participation::getSurvey)
            .distinct()
            .collect(Collectors.toList());
    }

    @Override
    public List<SurveyPoints> getCollectedPointsByMember(String memberId) {
        return dataProvider.getParticipations().stream()
            .filter(p -> p.getMember().getId().equals(memberId))
            .filter(p -> p.getStatus() == COMPLETED || p.getStatus() == FILTERED)
            .map(p -> new SurveyPoints(p.getSurvey().getId(), p.getStatus() == ParticipationStatus.COMPLETED
                ? Integer.parseInt(p.getSurvey().getCompletionPoints())
                : Integer.parseInt(p.getSurvey().getFilteredPoints())))
            .toList();
    }

    @Override
    public List<Member> getInvitableMembersForSurvey(String surveyId) {
        Set<String> participatedMemberIds = dataProvider.getParticipations().stream()
            .filter(p -> p.getSurvey().getId().equals(surveyId))
            .map(p -> p.getMember().getId())
            .collect(Collectors.toSet());
        return dataProvider.getMembers().stream()
            .filter(Member::isActive)
            .filter(m -> !participatedMemberIds.contains(m.getId()))
            .collect(Collectors.toList());
    }

    @Override
    public List<SurveyStatistics> getSurveyStatistics() {
        // Group participations by survey ID
        Map<String, List<Participation>> participationsBySurveyId = dataProvider.getParticipations().stream()
            .collect(Collectors.groupingBy(p -> p.getSurvey().getId()));

        return dataProvider.getSurveys().stream()
            .map(survey -> {
                List<Participation> surveyParticipations = participationsBySurveyId.getOrDefault(survey.getId(), List.of());

                long completes = surveyParticipations.stream()
                    .filter(p -> p.getStatus() == ParticipationStatus.COMPLETED)
                    .count();

                long filtered = surveyParticipations.stream()
                    .filter(p -> p.getStatus() == ParticipationStatus.FILTERED)
                    .count();

                long rejected = surveyParticipations.stream()
                    .filter(p -> p.getStatus() == ParticipationStatus.REJECTED)
                    .count();

                double averageLength = surveyParticipations.stream()
                    .mapToInt(Participation::getLength)
                    .average()
                    .orElse(0.0);

                return new SurveyStatistics(
                    survey.getId(),
                    survey.getName(),
                    completes,
                    filtered,
                    rejected,
                    averageLength
                );
            })
            .toList();
    }

}
