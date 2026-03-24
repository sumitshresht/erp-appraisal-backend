package com.dyno.erpappraisal.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class WorkPlanDto {
    private Long id;
    
    @NotBlank(message = "Objective cannot be blank")
    private String objective;
    
    private String target;
    private String achievement;
    
    @Size(max = 1000, message = "Shortfall reason must be under 1000 characters")
    private String shortfallReason;
}