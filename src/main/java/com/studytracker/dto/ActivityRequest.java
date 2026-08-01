package com.studytracker.dto;

import com.studytracker.enums.ActivityType;
import com.studytracker.enums.Difficulty;
import com.studytracker.enums.Priority;
import com.studytracker.enums.Status;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;

public class ActivityRequest {

    @NotNull(message = "Study date is required")
    private LocalDate studyDate;

    @NotBlank(message = "Please enter Topic")
    private String topic;

    @NotBlank(message = "Please enter Subtopic")
    private String subTopic;

    @NotNull
    @DecimalMin(value = "0.25", message = "Hours must be at least 0.25")
    @DecimalMax(value = "24", message = "Hours cannot exceed 24")
    private BigDecimal hours;

    @NotNull(message = "Activity type is required")
    private ActivityType activityType;

    @NotNull(message = "Difficulty is required")
    private Difficulty difficulty;

    @NotNull(message = "Priority is required")
    private Priority priority;

    @NotNull(message = "Status is required")
    private Status status;

    @Size(max = 500, message = "Remarks cannot exceed 500 characters")
    private String remarks;

    public ActivityRequest() {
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
}
