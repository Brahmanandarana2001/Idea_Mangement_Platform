package com.example.ideaservice.dto;

import com.example.ideaservice.entity.Idea;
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

    public IdeaDTO(Idea idea) {
        this.id = idea.getId();
        this.title = idea.getTitle();
        this.description = idea.getDescription();
        this.createdBy = idea.getCreatedBy();
        this.status = idea.getStatus();
    }
}
