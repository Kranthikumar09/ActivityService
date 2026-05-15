package com.activityservice.activity_service.controller;

import com.activityservice.activity_service.dto.ActivityRequest;
import com.activityservice.activity_service.dto.ActivityResponse;
import com.activityservice.activity_service.dto.ActivityStatsResponse;
import com.activityservice.activity_service.service.ActivityService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/activities")
@AllArgsConstructor
public class ActivityController {

    private final ActivityService activityService;

    @PostMapping
    public ResponseEntity<ActivityResponse> logActivity(@Valid @RequestBody ActivityRequest request) {
        ActivityResponse response = activityService.recordActivity(request);
        return ResponseEntity.status(201).body(response);
    }

    @GetMapping("/me")
    public ResponseEntity<List<ActivityResponse>> getMyActivities( @RequestHeader("X-Authenticated-User") String username) {
        return ResponseEntity.ok(activityService.getActivitiesForUser(username));
    }

    @GetMapping("/all")
    public ResponseEntity<List<ActivityResponse>> getAllActivities() {
        return ResponseEntity.ok(activityService.getAllActivities());
    }

    @GetMapping("/stats")
    public ResponseEntity<ActivityStatsResponse> getStats() {
        return ResponseEntity.ok(activityService.getStats());
    }

    @GetMapping("/health")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok("Activity Service is running on port 8082");
    }
}
