package com.jobportal.entity;

import com.jobportal.enums.CompanyType;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "jobs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String title;

    @NotBlank
    @Column(length = 5000, nullable = false)
    private String description;

    @NotBlank
    private String companyName;

    @NotBlank
    private String location;

    private String skillsRequired;   // comma-separated

    private Integer experienceRequired; // years

    private String salaryRange;

    @Enumerated(EnumType.STRING)
    @NotNull
    private CompanyType companyType;

    private boolean active = true;

    @CreationTimestamp
    private LocalDateTime postedAt;

    // ORM: Many jobs belong to one recruiter
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "recruiter_id", nullable = false)
    private User recruiter;

    // ORM: One job has many applications
    @OneToMany(mappedBy = "job", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Application> applications;
}
