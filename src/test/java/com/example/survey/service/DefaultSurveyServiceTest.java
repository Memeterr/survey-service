package com.example.survey.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.groups.Tuple.tuple;
import static org.mockito.Mockito.when;

import java.util.List;

import com.example.survey.domain.Member;
import com.example.survey.domain.Participation;
import com.example.survey.domain.ParticipationStatus;
import com.example.survey.domain.Survey;
import com.example.survey.domain.SurveyPoints;
import com.example.survey.domain.SurveyStatistics;
import com.example.survey.repository.DataProvider;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class DefaultSurveyServiceTest {

    @Mock
    private DataProvider dataProvider;

    @InjectMocks
    private DefaultSurveyService underTest;

    private Member member1 = new Member("m1", "Alice", "alice@email.com", true);
    private Member member2 = new Member("m2", "Bob", "bob@email.com", false);
    private Survey survey1 = new Survey("s1", "Survey 1", "10", "5", "2");
    private Survey survey2 = new Survey("s2", "Survey 2", "20", "10", "3");
    private Participation participation1 = Participation.builder()
        .member(member1)
        .survey(survey1)
        .status(ParticipationStatus.COMPLETED)
        .length(15)
        .build();
    private Participation participation2 = Participation.builder()
        .member(member1)
        .survey(survey2)
        .status(ParticipationStatus.FILTERED)
        .length(10)
        .build();
    private Participation participation3 = Participation.builder()
        .member(member2)
        .survey(survey1)
        .status(ParticipationStatus.REJECTED)
        .length(5)
        .build();

    @Test
    void getMembersByCompletedSurveys_shouldReturnMembersWhoCompletedSurvey() {
        // Given
        when(dataProvider.getParticipations()).thenReturn(List.of(participation1, participation2, participation3));

        // When
        var result = underTest.getMembersByCompletedSurveys("s1");

        // Then
        assertThat(result).containsExactly(member1);
    }

    @Test
    void getCompletedSurveysByMember_shouldReturnSurveysCompletedByMember() {
        // Given
        when(dataProvider.getParticipations()).thenReturn(List.of(participation1, participation2, participation3));

        // When
        var result = underTest.getCompletedSurveysByMember("m1");

        // Then
        assertThat(result).containsExactly(survey1);
    }

    @Test
    void getCollectedPointsByMember_shouldReturnPointsForCompletedAndFiltered() {
        // Given
        when(dataProvider.getParticipations()).thenReturn(List.of(participation1, participation2, participation3));

        // When
        var result = underTest.getCollectedPointsByMember("m1");

        // Then
        assertThat(result)
            .extracting(SurveyPoints::getSurveyId, SurveyPoints::getPoints)
            .containsExactlyInAnyOrder(
                tuple("s1", 5), // COMPLETED uses completionPoints
                tuple("s2", 3)  // FILTERED uses filteredPoints
            );
    }

    @Test
    void getInvitableMembersForSurvey_shouldReturnActiveMembersNotParticipated() {
        // Given
        when(dataProvider.getParticipations()).thenReturn(List.of(participation1, participation2, participation3));
        when(dataProvider.getMembers()).thenReturn(List.of(member1, member2));

        // When
        List<Member> result = underTest.getInvitableMembersForSurvey("s2");

        // Then
        // member1 participated in s2, member2 did not but is inactive
        assertThat(result).isEmpty();
    }

    @Test
    void getSurveyStatistics_shouldReturnCorrectStatistics() {
        // Given
        when(dataProvider.getSurveys()).thenReturn(List.of(survey1, survey2));
        when(dataProvider.getParticipations()).thenReturn(List.of(participation1, participation2, participation3));

        // When
        var result = underTest.getSurveyStatistics();

        // Then
        SurveyStatistics stats1 = result.stream().filter(s -> s.getSurveyId().equals("s1")).findFirst().orElseThrow();
        SurveyStatistics stats2 = result.stream().filter(s -> s.getSurveyId().equals("s2")).findFirst().orElseThrow();

        assertThat(stats1.getCompletes()).isEqualTo(1);
        assertThat(stats1.getFiltered()).isEqualTo(0);
        assertThat(stats1.getRejected()).isEqualTo(1);
        assertThat(stats1.getAverageLength()).isEqualTo(10.0); // (15+5)/2

        assertThat(stats2.getCompletes()).isEqualTo(0);
        assertThat(stats2.getFiltered()).isEqualTo(1);
        assertThat(stats2.getRejected()).isEqualTo(0);
        assertThat(stats2.getAverageLength()).isEqualTo(10.0); // only one participation
    }

}
