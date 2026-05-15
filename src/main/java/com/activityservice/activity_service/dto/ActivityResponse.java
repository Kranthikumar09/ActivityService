package com.activityservice.activity_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ActivityResponse {
    private String id;
    private String username;
    private String action;
    private String endpoint;
    private String method;
    private String ipAddress;
    private String correlationId;
    private String timestamp;
    private boolean success;
}
