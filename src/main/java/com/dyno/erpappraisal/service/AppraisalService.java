package com.dyno.erpappraisal.service;


import com.dyno.erpappraisal.dto.request.AppraisalRequest;
import com.dyno.erpappraisal.entity.Appraisal;
import com.dyno.erpappraisal.entity.Employee;
import com.dyno.erpappraisal.entity.SelfAssessment;
import com.dyno.erpappraisal.entity.WorkPlanAchievement;
import com.dyno.erpappraisal.mapper.AppraisalMapper;
import com.dyno.erpappraisal.repository.EmployeeRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

import com.dyno.erpappraisal.repository.AppraisalRepository;

@Service
@RequiredArgsConstructor
public class AppraisalService {

    private final AppraisalRepository appraisalRepository;
    private final EmployeeRepository employeeRepository;
    @Autowired
    private final AppraisalMapper appraisalMapper;


    @Transactional
    public Appraisal saveOrUpdateAppraisal(AppraisalRequest request, Long appraisalId) {

        // 1. Validate the Employee exists
        Employee employee = employeeRepository.findById(request.getEmployeeId())
                .orElseThrow(() -> new RuntimeException("Employee not found with ID: " + request.getEmployeeId()));

        Appraisal appraisal;

        // 2. Fetch existing or Initialize new
        if (appraisalId != null) {
            appraisal = appraisalRepository.findById(appraisalId)
                    .orElseThrow(() -> new RuntimeException("Appraisal not found with ID: " + appraisalId));

            // Update base fields
            appraisal.setAppraisalYear(request.getAppraisalYear());
            appraisal.setQuarter(request.getQuarter());
            appraisal.setStatus(request.getStatus());

            // Clear existing collections to let JPA's orphanRemoval clean up deleted items
            if (appraisal.getWorkPlans() != null) {
                appraisal.getWorkPlans().clear();
            }
        } else {
            // Use Mapper for new entity creation
            appraisal = appraisalMapper.toEntity(request);
            appraisal.setEmployee(employee);
        }

        // 3. Map and Link Work Plans (One-to-Many)
        if (request.getWorkPlans() != null && !request.getWorkPlans().isEmpty()) {
            List<WorkPlanAchievement> workPlans = request.getWorkPlans().stream()
                    .map(dto -> {
                        WorkPlanAchievement entity = appraisalMapper.toWorkPlanEntity(dto);
                        // CRITICAL: Set the bidirectional relationship
                        entity.setAppraisal(appraisal);
                        return entity;
                    }).collect(Collectors.toList());

            if (appraisalId != null) {
                appraisal.getWorkPlans().addAll(workPlans);
            } else {
                appraisal.setWorkPlans(workPlans);
            }
        }

        // 4. Map and Link Self Assessment (One-to-One)
        if (request.getSelfAssessment() != null) {
            // Assuming you added `SelfAssessment toSelfAssessmentEntity(SelfAssessmentDto dto)` to the Mapper
            SelfAssessment selfAssessment = new SelfAssessment();
            selfAssessment.setStrengths(request.getSelfAssessment().getStrengths());
            selfAssessment.setAreasOfImprovement(request.getSelfAssessment().getAreasOfImprovement());

            // CRITICAL: Set the bidirectional relationship
            selfAssessment.setAppraisal(appraisal);

            appraisal.setSelfAssessment(selfAssessment);
        }

        // 5. Save the Parent (CascadeType.ALL will automatically save the WorkPlans and SelfAssessment)
        return appraisalRepository.save(appraisal);
    }
}