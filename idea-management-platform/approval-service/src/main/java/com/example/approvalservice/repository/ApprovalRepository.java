package com.example.approvalservice.repository;

import com.example.approvalservice.entity.Approval;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface ApprovalRepository {

    Approval save(Approval approval);

    Optional<Approval> findByIdeaId(Long ideaId);

    Page<Approval> findAll(Pageable pageable);

}
