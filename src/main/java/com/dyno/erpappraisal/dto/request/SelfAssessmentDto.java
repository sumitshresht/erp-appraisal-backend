package com.dyno.erpappraisal.dto.request;

import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class SelfAssessmentDto {
    private Long id;

    @Size(max = 2000, message = "Strengths description cannot exceed 2000 characters")
    private String strengths;

    @Size(max = 2000, message = "Areas of improvement description cannot exceed 2000 characters")
    private String areasOfImprovement;
}