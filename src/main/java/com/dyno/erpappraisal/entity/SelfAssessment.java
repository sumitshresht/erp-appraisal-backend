package com.dyno.erpappraisal.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "self_assessments")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class SelfAssessment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "appraisal_id", nullable = false)
    private Appraisal appraisal;

    @Column(length = 2000)
    private String strengths;

    @Column(length = 2000)
    private String areasOfImprovement;
}