package com.studytracker.service;

import com.studytracker.dto.ActivityRequest;
import com.studytracker.dto.ActivityResponse;
import com.studytracker.exception.ResourceNotFoundException;
import com.studytracker.model.Activity;
import com.studytracker.repository.ActivityRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ActivityService {

    private final ActivityRepository activityRepository;

    public ActivityService(ActivityRepository activityRepository) {
        this.activityRepository = activityRepository;
    }

    public ActivityResponse createActivity(ActivityRequest request) {
        Activity activity = new Activity();
        updateActivityFromRequest(activity, request);
        Activity saved = activityRepository.save(activity);
        return ActivityResponse.fromEntity(saved);
    }

    public List<ActivityResponse> getAllActivities() {
        return activityRepository.findAllByOrderByStudyDateDescCreatedAtDesc().stream()
                .map(ActivityResponse::fromEntity)
                .collect(Collectors.toList());
    }

    public ActivityResponse getActivityById(Long id) {
        Activity activity = activityRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Activity not found with id: " + id));
        return ActivityResponse.fromEntity(activity);
    }

    public ActivityResponse updateActivity(Long id, ActivityRequest request) {
        Activity activity = activityRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Activity not found with id: " + id));
        updateActivityFromRequest(activity, request);
        Activity updated = activityRepository.save(activity);
        return ActivityResponse.fromEntity(updated);
    }

    public void deleteActivity(Long id) {
        if (!activityRepository.existsById(id)) {
            throw new ResourceNotFoundException("Activity not found with id: " + id);
        }
        activityRepository.deleteById(id);
    }

    public List<ActivityResponse> getActivitiesByDate(LocalDate date) {
        return activityRepository.findByStudyDateOrderByCreatedAtDesc(date).stream()
                .map(ActivityResponse::fromEntity)
                .collect(Collectors.toList());
    }

    public List<String> getDistinctTopics() {
        return activityRepository.findDistinctTopics();
    }

    public List<ActivityResponse> searchActivities(String query) {
        return activityRepository.findByTopicContainingIgnoreCaseOrSubTopicContainingIgnoreCaseOrRemarksContainingIgnoreCase(query, query, query).stream()
                .map(ActivityResponse::fromEntity)
                .collect(Collectors.toList());
    }

    private void updateActivityFromRequest(Activity activity, ActivityRequest request) {
        activity.setStudyDate(request.getStudyDate());
        activity.setTopic(request.getTopic());
        activity.setSubTopic(request.getSubTopic());
        activity.setHours(request.getHours());
        activity.setActivityType(request.getActivityType());
        activity.setDifficulty(request.getDifficulty());
        activity.setPriority(request.getPriority());
        activity.setStatus(request.getStatus());
        activity.setRemarks(request.getRemarks());
    }
}
