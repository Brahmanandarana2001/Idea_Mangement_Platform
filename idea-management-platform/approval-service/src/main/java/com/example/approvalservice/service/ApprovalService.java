package com.example.approvalservice.service;

import com.example.approvalservice.dto.ApprovalDTO;
import com.example.approvalservice.dto.IdeaDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ApprovalService {

    void createApproval(IdeaDTO ideaDTO);

    Page<ApprovalDTO> getAllApprovals(Pageable pageable);

    void approveIdea(Long ideaId);

    void rejectIdea(Long ideaId);
}
