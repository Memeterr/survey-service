package com.example.survey.service;

import java.util.List;

import com.example.survey.domain.Member;
import com.example.survey.domain.Survey;
import com.example.survey.domain.SurveyPoints;
import com.example.survey.domain.SurveyStatistics;

/**
 * Service interface for survey-related operations.
 */
public interface SurveyService {

    /**
     * a) Fetch all the respondents who completed the questionnaire for the given survey id.
     *
     * @param surveyId the unique identifier of the survey
     * @return a list of {@link Member} objects who completed the questionnaire for the specified survey
     */
    List<Member> getMembersByCompletedSurveys(String surveyId);

    /**
     * b) Fetch all the surveys that were completed by the given member id.
     *
     * @param memberId the unique identifier of the member
     * @return a list of {@link Survey} objects that the specified member has completed
     */
    List<Survey> getCompletedSurveysByMember(String memberId);

    /**
     * c) Fetch the list of points (with the related survey id) that the member collected so far.
     *
     * @param memberId the unique identifier of the member
     * @return a list of {@link SurveyPoints} objects containing the survey id and the points collected by the member
     */
    List<SurveyPoints> getCollectedPointsByMember(String memberId);

    /**
     * d) Fetch the list of members who can be invited for the given survey (not participated in that survey yet and active).
     *
     * @param surveyId the unique identifier of the survey
     * @return a list of {@link Member} objects who are active and have not participated in the specified survey
     */
    List<Member> getInvitableMembersForSurvey(String surveyId);

    /**
     * e) Fetch the list of surveys with statistics.
     * <p>
     * Each statistics entry should contain the following fields:
     * <ul>
     *     <li>survey id</li>
     *     <li>survey name</li>
     *     <li>number of completes</li>
     *     <li>number of filtered participants</li>
     *     <li>number of rejected participants</li>
     *     <li>average length of time spent on survey (Participation.length)</li>
     * </ul>
     *
     * @return a list of {@link SurveyStatistics} objects containing statistics for each survey
     */
    List<SurveyStatistics> getSurveyStatistics();
}
