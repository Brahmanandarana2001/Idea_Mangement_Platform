package com.example.analyticsservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class IdeaDTO {
    private Long id;
    private String title;
    private String description;
    private String createdBy;
    private String status;
}
