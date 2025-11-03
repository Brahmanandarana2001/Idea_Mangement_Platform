package com.example.votecommentservice.service;

import com.example.votecommentservice.dto.CommentDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CommentService {

    CommentDTO addComment(CommentDTO commentDTO);

    Page<CommentDTO> getCommentsByIdeaId(Long ideaId, Pageable pageable);
}
