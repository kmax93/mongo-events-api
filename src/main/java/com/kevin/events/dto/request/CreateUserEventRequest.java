package com.kevin.events.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.Map;

@Data
public class CreateUserEventRequest {

    @NotBlank(message = "userId is required")
    private String userId;

    @NotBlank(message = "eventType is required")
    private String eventType;

    private Map<String, Object> metadata;

}