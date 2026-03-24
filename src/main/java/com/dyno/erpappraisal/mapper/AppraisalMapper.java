package com.dyno.erpappraisal.mapper;


import com.dyno.erpappraisal.config.GlobalMapperConfig;

import com.dyno.erpappraisal.dto.request.AppraisalRequest;
import com.dyno.erpappraisal.dto.request.WorkPlanDto;
import com.dyno.erpappraisal.entity.Appraisal;
import com.dyno.erpappraisal.entity.WorkPlanAchievement;
import org.mapstruct.Mapper;

import org.mapstruct.Mapping;
import org.springframework.stereotype.Component;

@Component
@Mapper(config = GlobalMapperConfig.class, componentModel = "spring")
public interface AppraisalMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "employee", ignore = true)
    @Mapping(target = "workPlans", ignore = true) // Handle manualy in service for bi-directional mapping
    @Mapping(target = "selfAssessment", ignore = true) // Handle manualy in service
    Appraisal toEntity(AppraisalRequest request);

    @Mapping(target = "appraisal", ignore = true)
    WorkPlanAchievement toWorkPlanEntity(WorkPlanDto dto);
}