package com.dyno.erpappraisal.entity;


import com.dyno.erpappraisal.enums.AppraisalStatus;
import com.dyno.erpappraisal.enums.Quarter;
import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "appraisals")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Appraisal {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    @Column(nullable = false)
    private Integer appraisalYear;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Quarter quarter;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AppraisalStatus status; // DRAFT or SUBMITTED

    @OneToMany(mappedBy = "appraisal", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<WorkPlanAchievement> workPlans;

    @OneToOne(mappedBy = "appraisal", cascade = CascadeType.ALL, orphanRemoval = true)
    private SelfAssessment selfAssessment;
    
    // Add other normalized OneToMany/OneToOne relationships here (Trainings, Certifications, etc.)
}