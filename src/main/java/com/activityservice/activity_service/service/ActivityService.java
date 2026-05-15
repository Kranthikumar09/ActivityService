package com.activityservice.activity_service.service;

import com.activityservice.activity_service.dto.ActivityRequest;
import com.activityservice.activity_service.dto.ActivityResponse;
import com.activityservice.activity_service.dto.ActivityStatsResponse;
import com.activityservice.activity_service.model.ActivityDocument;
import com.activityservice.activity_service.repository.ActivityRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class ActivityService {

    private final ActivityRepository activityRepository;

    public ActivityResponse recordActivity(ActivityRequest request) {

        ActivityDocument document = ActivityDocument.builder()
                .username(request.getUsername())
                .action(request.getAction())
                .endpoint(request.getEndpoint())
                .method(request.getMethod())
                .ipAddress(request.getIpAddress())
                .correlationId(request.getCorrelationId())
                .timestamp(LocalDateTime.now())
                .success(request.isSuccess())
                .build();

        ActivityDocument saved = activityRepository.save(document);

        return mapToResponse(saved);

    }

    public List<ActivityResponse> getActivitiesForUser(String username) {
        return activityRepository.findByUsernameOrderByTimestampDesc(username)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public List<ActivityResponse> getAllActivities() {
        return activityRepository.findAllByOrderByTimestampDesc()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public ActivityStatsResponse getStats() {
        long totalActivities = activityRepository.count();
        long successfulActivities = activityRepository.countBySuccess(true);
        long failedActivities = activityRepository.countBySuccess(false);

        return new ActivityStatsResponse(totalActivities, successfulActivities, failedActivities);
    }

    private ActivityResponse mapToResponse(ActivityDocument doc) {
        return new ActivityResponse(
                doc.getId(),
                doc.getUsername(),
                doc.getAction(),
                doc.getEndpoint(),
                doc.getMethod(),
                doc.getIpAddress(),
                doc.getCorrelationId(),
                doc.getTimestamp().toString(),
                doc.isSuccess()
        );
    }


}
