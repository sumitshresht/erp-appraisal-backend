package com.dyno.erpappraisal.config;

import org.mapstruct.MapperConfig;   // ✅ ADD THES IMPORT
import org.mapstruct.ReportingPolicy;

@MapperConfig(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface GlobalMapperConfig {
}