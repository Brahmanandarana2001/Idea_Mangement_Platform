package com.example.approvalservice.controller;

import com.example.approvalservice.dto.ApprovalDTO;
import com.example.approvalservice.service.ApprovalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/approvals")
public class ApprovalController {

    @Autowired
    private ApprovalService approvalService;

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Page<ApprovalDTO>> getAllApprovals(Pageable pageable) {
        return ResponseEntity.ok(approvalService.getAllApprovals(pageable));
    }

    @PostMapping("/{ideaId}/approve")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> approveIdea(@PathVariable Long ideaId) {
        approvalService.approveIdea(ideaId);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{ideaId}/reject")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> rejectIdea(@PathVariable Long ideaId) {
        approvalService.rejectIdea(ideaId);
        return ResponseEntity.ok().build();
    }
}
