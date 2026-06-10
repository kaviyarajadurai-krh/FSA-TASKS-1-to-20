package com.jobportal.dto;

import com.jobportal.enums.CompanyType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class JobDto {

    @NotBlank(message = "Job title is required")
    private String title;

    @NotBlank(message = "Job description is required")
    private String description;

    @NotBlank(message = "Company name is required")
    private String companyName;

    @NotBlank(message = "Location is required")
    private String location;

    private String skillsRequired;

    private Integer experienceRequired;

    private String salaryRange;

    @NotNull(message = "Company type is required")
    private CompanyType companyType;
}
