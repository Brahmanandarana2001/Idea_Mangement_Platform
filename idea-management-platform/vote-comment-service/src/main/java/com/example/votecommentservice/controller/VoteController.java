package com.example.votecommentservice.controller;

import com.example.votecommentservice.dto.VoteDTO;
import com.example.votecommentservice.service.VoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/votes")
public class VoteController {

    @Autowired
    private VoteService voteService;

    @PostMapping
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<Void> addVote(@RequestBody VoteDTO voteDTO, @RequestHeader("X-auth-user-id") String userId) {
        voteDTO.setUserId(userId);
        voteService.addVote(voteDTO);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{ideaId}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<Void> removeVote(@PathVariable Long ideaId, @RequestHeader("X-auth-user-id") String userId) {
        voteService.removeVote(ideaId, userId);
        return ResponseEntity.ok().build();
    }
}
