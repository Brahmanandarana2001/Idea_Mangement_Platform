package com.example.votecommentservice.service;

import com.example.votecommentservice.dto.CommentDTO;
import com.example.votecommentservice.entity.Comment;
import com.example.votecommentservice.repository.CommentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class CommentServiceImpl implements CommentService {

    @Autowired
    private CommentRepository commentRepository;

    @Override
    public CommentDTO addComment(CommentDTO commentDTO) {
        Comment comment = new Comment();
        comment.setIdeaId(commentDTO.getIdeaId());
        comment.setUserId(commentDTO.getUserId());
        comment.setText(commentDTO.getText());
        Comment savedComment = commentRepository.save(comment);
        return new CommentDTO(savedComment);
    }

    @Override
    public Page<CommentDTO> getCommentsByIdeaId(Long ideaId, Pageable pageable) {
        return commentRepository.findByIdeaId(ideaId, pageable).map(CommentDTO::new);
    }
}
