package com.dyno.erpappraisal.dto.request;


import com.dyno.erpappraisal.enums.AppraisalStatus;
import com.dyno.erpappraisal.enums.Quarter;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.util.List;

@Data
public class AppraisalRequest {
    @NotNull(message = "Employee ID is required")
    private Long employeeId;
    
    @NotNull(message = "Year is required")
    private Integer appraisalYear;
    
    @NotNull(message = "Quarter is required")
    private Quarter quarter;
    
    @NotNull(message = "Status is required")
    private AppraisalStatus status;

    @Valid
    private List<WorkPlanDto> workPlans;
    
    @Valid
    private SelfAssessmentDto selfAssessment;
}