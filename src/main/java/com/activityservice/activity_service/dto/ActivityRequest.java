package com.activityservice.activity_service.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ActivityRequest {

    @NotBlank
    private String username;
    @NotBlank
    private String action;
    @NotBlank
    private String endpoint;
    @NotBlank
    private String method;
    private String ipAddress;
    private String correlationId;
    private boolean success;

}
