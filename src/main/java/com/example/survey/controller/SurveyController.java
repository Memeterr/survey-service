package com.example.survey.controller;

import java.util.List;

import com.example.survey.domain.Member;
import com.example.survey.domain.Survey;
import com.example.survey.domain.SurveyPoints;
import com.example.survey.domain.SurveyStatistics;
import com.example.survey.service.SurveyService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/v1")
public class SurveyController {

    private final SurveyService surveyService;

    @GetMapping("/surveys/{surveyId}/completed-members")
    public List<Member> getCompletedMembers(@PathVariable String surveyId) {
        return surveyService.getMembersByCompletedSurveys(surveyId);
    }

    @GetMapping("/members/{memberId}/completed-surveys")
    public List<Survey> getCompletedSurveys(@PathVariable String memberId) {
        return surveyService.getCompletedSurveysByMember(memberId);
    }

    @GetMapping("/members/{memberId}/collected-points")
    public List<SurveyPoints> getCollectedPoints(@PathVariable String memberId) {
        return surveyService.getCollectedPointsByMember(memberId);
    }

    @GetMapping("/surveys/{surveyId}/invitable-members")
    public List<Member> getInvitableMembers(@PathVariable String surveyId) {
        return surveyService.getInvitableMembersForSurvey(surveyId);
    }

    @GetMapping("/surveys/statistics")
    public List<SurveyStatistics> getSurveyStatistics() {
        return surveyService.getSurveyStatistics();
    }

}
