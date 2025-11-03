package com.example.approvalservice.dto;

import com.example.approvalservice.entity.Approval;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApprovalDTO {

    private Long id;
    private Long ideaId;
    private String status;

    public ApprovalDTO(Approval approval) {
        this.id = approval.getId();
        this.ideaId = approval.getIdeaId();
        this.status = approval.getStatus();
    }
}
