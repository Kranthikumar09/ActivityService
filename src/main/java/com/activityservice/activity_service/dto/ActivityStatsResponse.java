package com.activityservice.activity_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ActivityStatsResponse {
    private long totalActivities;
    private long successfulActivities;
    private long failedActivities;
}
