package com.example.survey.repository;

import java.util.List;

import com.example.survey.domain.Member;
import com.example.survey.domain.Participation;
import com.example.survey.domain.Survey;

/**
 * Interface for providing access to survey-related domain data.
 * <p>
 * Implementations supply lists of members, surveys, and participations,
 * typically loaded from a persistent or external source.
 * </p>
 */
public interface DataProvider {

    /**
     * Returns the list of all members.
     *
     * @return a list of {@link Member} objects
     */
    List<Member> getMembers();

    /**
     * Returns the list of all surveys.
     *
     * @return a list of {@link Survey} objects
     */
    List<Survey> getSurveys();

    /**
     * Returns the list of all participations.
     *
     * @return a list of {@link Participation} objects
     */
    List<Participation> getParticipations();

}
