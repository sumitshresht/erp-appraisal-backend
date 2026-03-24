package com.dyno.erpappraisal.controller;


import com.dyno.erpappraisal.dto.request.AppraisalRequest;
import com.dyno.erpappraisal.dto.response.ApiResponse;
import com.dyno.erpappraisal.service.AppraisalService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/appraisal/section2")
@RequiredArgsConstructor
public class SectionTwoController {

    private final AppraisalService appraisalService;

    @PostMapping
    public ResponseEntity<ApiResponse> createDraftOrSubmit(@Valid @RequestBody AppraisalRequest request) {
        appraisalService.saveOrUpdateAppraisal(request, null);
        String msg = request.getStatus().name().equals("SUBMITTED") ? "Appraisal Submitted" : "Draft Saved";
        return ResponseEntity.ok(new ApiResponse(true, msg, null));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse> updateAppraisal(@PathVariable Long id, @Valid @RequestBody AppraisalRequest request) {
        appraisalService.saveOrUpdateAppraisal(request, id);
        return ResponseEntity.ok(new ApiResponse(true, "Appraisal Updated Successfully", null));
    }
}