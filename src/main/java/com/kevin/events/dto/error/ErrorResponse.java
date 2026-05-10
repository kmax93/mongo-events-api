package com.kevin.events.dto.error;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class ErrorResponse {

    private int status;

    private String statusDescription;

    private String message;

    private LocalDateTime timestamp;

}