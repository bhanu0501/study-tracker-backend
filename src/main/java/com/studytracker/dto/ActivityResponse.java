package com.studytracker.dto;

import com.studytracker.enums.ActivityType;
import com.studytracker.enums.Difficulty;
import com.studytracker.enums.Priority;
import com.studytracker.enums.Status;
import com.studytracker.model.Activity;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class ActivityResponse {
    private Long id;
    private LocalDate studyDate;
    private String topic;
    private String subTopic;
    private BigDecimal hours;
    private ActivityType activityType;
    private Difficulty difficulty;
    private Priority priority;
    private Status status;
    private String remarks;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public ActivityResponse() {}

    public static ActivityResponse fromEntity(Activity activity) {
        if (activity == null) {
            return null;
        }
        ActivityResponse response = new ActivityResponse();
        response.setId(activity.getId());
        response.setStudyDate(activity.getStudyDate());
        response.setTopic(activity.getTopic());
        response.setSubTopic(activity.getSubTopic());
        response.setHours(activity.getHours());
        response.setActivityType(activity.getActivityType());
        response.setDifficulty(activity.getDifficulty());
        response.setPriority(activity.getPriority());
        response.setStatus(activity.getStatus());
        response.setRemarks(activity.getRemarks());
        response.setCreatedAt(activity.getCreatedAt());
        response.setUpdatedAt(activity.getUpdatedAt());
        return response;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getStudyDate() {
        return studyDate;
    }

    public void setStudyDate(LocalDate studyDate) {
        this.studyDate = studyDate;
    }

    public String getTopic() {
        return topic;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }

    public String getSubTopic() {
        return subTopic;
    }

    public void setSubTopic(String subTopic) {
        this.subTopic = subTopic;
    }

    public BigDecimal getHours() {
        return hours;
    }

    public void setHours(BigDecimal hours) {
        this.hours = hours;
    }

    public ActivityType getActivityType() {
        return activityType;
    }

    public void setActivityType(ActivityType activityType) {
        this.activityType = activityType;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(Difficulty difficulty) {
        this.difficulty = difficulty;
    }

    public Priority getPriority() {
        return priority;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
