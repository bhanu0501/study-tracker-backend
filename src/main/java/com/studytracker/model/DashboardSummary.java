package com.studytracker.model;

import java.math.BigDecimal;

public class DashboardSummary {
    private BigDecimal totalStudyHours;
    private int completedActivities;
    private int pendingActivities;
    private int totalActivities;
    private double completionPercentage;
    private String mostStudiedTopic;
    private String leastStudiedTopic;

    public DashboardSummary() {
    }

    public BigDecimal getTotalStudyHours() {
        return totalStudyHours;
    }

    public void setTotalStudyHours(BigDecimal totalStudyHours) {
        this.totalStudyHours = totalStudyHours;
    }

    public int getCompletedActivities() {
        return completedActivities;
    }

    public void setCompletedActivities(int completedActivities) {
        this.completedActivities = completedActivities;
    }

    public int getPendingActivities() {
        return pendingActivities;
    }

    public void setPendingActivities(int pendingActivities) {
        this.pendingActivities = pendingActivities;
    }

    public int getTotalActivities() {
        return totalActivities;
    }

    public void setTotalActivities(int totalActivities) {
        this.totalActivities = totalActivities;
    }

    public double getCompletionPercentage() {
        return completionPercentage;
    }

    public void setCompletionPercentage(double completionPercentage) {
        this.completionPercentage = completionPercentage;
    }

    public String getMostStudiedTopic() {
        return mostStudiedTopic;
    }

    public void setMostStudiedTopic(String mostStudiedTopic) {
        this.mostStudiedTopic = mostStudiedTopic;
    }

    public String getLeastStudiedTopic() {
        return leastStudiedTopic;
    }

    public void setLeastStudiedTopic(String leastStudiedTopic) {
        this.leastStudiedTopic = leastStudiedTopic;
    }
}
