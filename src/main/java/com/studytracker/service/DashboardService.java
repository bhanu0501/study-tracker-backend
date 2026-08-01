package com.studytracker.service;

import com.studytracker.enums.Status;
import com.studytracker.model.Activity;
import com.studytracker.model.DashboardSummary;
import com.studytracker.repository.ActivityRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class DashboardService {

    private final ActivityRepository activityRepository;

    public DashboardService(ActivityRepository activityRepository) {
        this.activityRepository = activityRepository;
    }

    public DashboardSummary getSummaryByDate(LocalDate date) {
        List<Activity> activities = activityRepository.findByStudyDateOrderByCreatedAtDesc(date);

        DashboardSummary summary = new DashboardSummary();
        summary.setTotalActivities(activities.size());

        BigDecimal totalHours = BigDecimal.ZERO;
        int completed = 0;

        for (Activity a : activities) {
            totalHours = totalHours.add(a.getHours());
            if (a.getStatus() == Status.COMPLETED) {
                completed++;
            }
        }

        summary.setTotalStudyHours(totalHours);
        summary.setCompletedActivities(completed);
        summary.setPendingActivities(activities.size() - completed);

        if (activities.isEmpty()) {
            summary.setCompletionPercentage(0.0);
        } else {
            summary.setCompletionPercentage(((double) completed / activities.size()) * 100);
        }

        Map<String, BigDecimal> hoursPerTopic = activities.stream()
                .collect(Collectors.groupingBy(Activity::getTopic,
                        Collectors.reducing(BigDecimal.ZERO, Activity::getHours, BigDecimal::add)));

        if (!hoursPerTopic.isEmpty()) {
            String mostStudied = null;
            BigDecimal max = BigDecimal.valueOf(-1);
            String leastStudied = null;
            BigDecimal min = null;

            for (Map.Entry<String, BigDecimal> entry : hoursPerTopic.entrySet()) {
                if (entry.getValue().compareTo(max) > 0) {
                    max = entry.getValue();
                    mostStudied = entry.getKey();
                }
                if (entry.getValue().compareTo(BigDecimal.ZERO) > 0) {
                    if (min == null || entry.getValue().compareTo(min) < 0) {
                        min = entry.getValue();
                        leastStudied = entry.getKey();
                    }
                }
            }
            summary.setMostStudiedTopic(mostStudied);
            summary.setLeastStudiedTopic(leastStudied);
        }

        return summary;
    }
}
