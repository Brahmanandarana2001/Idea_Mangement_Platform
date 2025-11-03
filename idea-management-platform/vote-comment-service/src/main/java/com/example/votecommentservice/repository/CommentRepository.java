package com.example.votecommentservice.repository;

import com.example.votecommentservice.entity.Comment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CommentRepository {

    Comment save(Comment comment);

    Page<Comment> findByIdeaId(Long ideaId, Pageable pageable);
}
