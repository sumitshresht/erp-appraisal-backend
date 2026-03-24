package com.dyno.erpappraisal.repository;


import com.dyno.erpappraisal.entity.Appraisal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AppraisalRepository extends JpaRepository<Appraisal, Long> {
    List<Appraisal> findByEmployeeId(Long employeeId);
    boolean existsByEmployeeIdAndAppraisalYearAndQuarter(Long employeeId, Integer year, com.dyno.erpappraisal.enums.Quarter quarter);
}