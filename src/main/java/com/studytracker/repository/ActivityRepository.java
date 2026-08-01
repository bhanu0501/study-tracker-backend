package com.studytracker.repository;

import com.studytracker.enums.Status;
import com.studytracker.model.Activity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ActivityRepository extends JpaRepository<Activity, Long> {

    List<Activity> findByStudyDateOrderByCreatedAtDesc(LocalDate studyDate);

    List<Activity> findAllByOrderByStudyDateDescCreatedAtDesc();

    @Query("SELECT DISTINCT a.topic FROM Activity a WHERE a.studyDate = :studyDate")
    List<String> findDistinctTopicsByStudyDate(LocalDate studyDate);

    List<Activity> findByStudyDateAndStatus(LocalDate date, Status status);

    List<Activity> findByTopicContainingIgnoreCaseOrSubTopicContainingIgnoreCaseOrRemarksContainingIgnoreCase(String topic, String subTopic, String remarks);

    @Query("SELECT DISTINCT a.topic FROM Activity a ORDER BY a.topic")
    List<String> findDistinctTopics();
}
