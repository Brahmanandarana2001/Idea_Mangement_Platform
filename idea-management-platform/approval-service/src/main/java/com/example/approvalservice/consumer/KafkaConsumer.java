package com.example.approvalservice.consumer;

import com.example.approvalservice.dto.IdeaDTO;
import com.example.approvalservice.service.ApprovalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaConsumer {

    @Autowired
    private ApprovalService approvalService;

    @KafkaListener(topics = "idea-created", groupId = "approval-group")
    public void consume(IdeaDTO ideaDTO) {
        approvalService.createApproval(ideaDTO);
    }
}
