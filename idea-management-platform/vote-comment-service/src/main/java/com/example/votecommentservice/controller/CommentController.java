package com.example.votecommentservice.controller;

import com.example.votecommentservice.dto.CommentDTO;
import com.example.votecommentservice.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/comments")
public class CommentController {

    @Autowired
    private CommentService commentService;

    @PostMapping
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<CommentDTO> addComment(@RequestBody CommentDTO commentDTO, @RequestHeader("X-auth-user-id") String userId) {
        commentDTO.setUserId(userId);
        return ResponseEntity.ok(commentService.addComment(commentDTO));
    }

    @GetMapping("/{ideaId}")
    public ResponseEntity<Page<CommentDTO>> getCommentsByIdeaId(@PathVariable Long ideaId, Pageable pageable) {
        return ResponseEntity.ok(commentService.getCommentsByIdeaId(ideaId, pageable));
    }
}
