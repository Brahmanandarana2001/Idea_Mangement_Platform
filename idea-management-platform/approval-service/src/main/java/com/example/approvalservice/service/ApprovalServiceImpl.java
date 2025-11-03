package com.example.approvalservice.service;

import com.example.approvalservice.dto.ApprovalDTO;
import com.example.approvalservice.dto.IdeaDTO;
import com.example.approvalservice.entity.Approval;
import com.example.approvalservice.exception.ApprovalNotFoundException;
import com.example.approvalservice.repository.ApprovalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ApprovalServiceImpl implements ApprovalService {

    @Autowired
    private ApprovalRepository approvalRepository;

    @Autowired
    private RestTemplate restTemplate;

    @Override
    public void createApproval(IdeaDTO ideaDTO) {
        Approval approval = new Approval();
        approval.setIdeaId(ideaDTO.getId());
        approval.setStatus("PENDING");
        approvalRepository.save(approval);
    }

    @Override
    public Page<ApprovalDTO> getAllApprovals(Pageable pageable) {
        return approvalRepository.findAll(pageable).map(ApprovalDTO::new);
    }

    @Override
    public void approveIdea(Long ideaId) {
        Approval approval = approvalRepository.findByIdeaId(ideaId).orElseThrow(() -> new ApprovalNotFoundException("Approval not found"));
        approval.setStatus("APPROVED");
        approvalRepository.save(approval);
        restTemplate.put("http://idea-service/ideas/" + ideaId + "/status/APPROVED", null);
    }

    @Override
    public void rejectIdea(Long ideaId) {
        Approval approval = approvalRepository.findByIdeaId(ideaId).orElseThrow(() -> new ApprovalNotFoundException("Approval not found"));
        approval.setStatus("REJECTED");
        approvalRepository.save(approval);
        restTemplate.put("http://idea-service/ideas/" + ideaId + "/status/REJECTED", null);
    }
}
