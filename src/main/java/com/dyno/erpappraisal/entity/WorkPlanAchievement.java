package com.dyno.erpappraisal.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "work_plan_achievements")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class WorkPlanAchievement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "appraisal_id", nullable = false)
    private Appraisal appraisal;

    private String objective;
    private String target;
    private String achievement;
    
    @Column(length = 1000) // ~150 words
    private String shortfallReason;
}