package com.example.survey.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import com.example.survey.domain.Member;
import com.example.survey.domain.Survey;
import com.example.survey.domain.SurveyPoints;
import com.example.survey.domain.SurveyStatistics;
import com.example.survey.service.SurveyService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(SurveyController.class)
public class SurveyControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private SurveyService surveyService;

    @Test
    void getCompletedMembers_shouldReturnListOfMembers() throws Exception {
        Member member = new Member("m1", "Alice", "alice@email.com", true);
        Mockito.when(surveyService.getMembersByCompletedSurveys("s1"))
            .thenReturn(List.of(member));

        mockMvc.perform(get("/v1/surveys/s1/completed-members"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].id").value("m1"))
            .andExpect(jsonPath("$[0].name").value("Alice"));
    }

    @Test
    void getCompletedSurveys_shouldReturnListOfSurveys() throws Exception {
        Survey survey = new Survey("s1", "Survey 1", "10", "5", "2");
        Mockito.when(surveyService.getCompletedSurveysByMember("m1"))
            .thenReturn(List.of(survey));

        mockMvc.perform(get("/v1/members/m1/completed-surveys"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].id").value("s1"))
            .andExpect(jsonPath("$[0].name").value("Survey 1"));
    }

    @Test
    void getCollectedPoints_shouldReturnListOfSurveyPoints() throws Exception {
        SurveyPoints points = new SurveyPoints("s1", 10);
        Mockito.when(surveyService.getCollectedPointsByMember("m1"))
            .thenReturn(List.of(points));

        mockMvc.perform(get("/v1/members/m1/collected-points"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].surveyId").value("s1"))
            .andExpect(jsonPath("$[0].points").value(10));
    }

    @Test
    void getInvitableMembers_shouldReturnListOfMembers() throws Exception {
        Member member = new Member("m2", "Bob", "bob@email.com", true);
        Mockito.when(surveyService.getInvitableMembersForSurvey("s1"))
            .thenReturn(List.of(member));

        mockMvc.perform(get("/v1/surveys/s1/invitable-members"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].id").value("m2"))
            .andExpect(jsonPath("$[0].name").value("Bob"));
    }

    @Test
    void getSurveyStatistics_shouldReturnListOfSurveyStatistics() throws Exception {
        SurveyStatistics stats = new SurveyStatistics("s1", "Survey 1", 1, 0, 0, 10.0);
        Mockito.when(surveyService.getSurveyStatistics())
            .thenReturn(List.of(stats));

        mockMvc.perform(get("/v1/surveys/statistics"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].surveyId").value("s1"))
            .andExpect(jsonPath("$[0].surveyName").value("Survey 1"))
            .andExpect(jsonPath("$[0].completes").value(1))
            .andExpect(jsonPath("$[0].averageLength").value(10.0));
    }
}
