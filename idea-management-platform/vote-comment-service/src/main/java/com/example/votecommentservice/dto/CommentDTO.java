package com.example.votecommentservice.dto;

import com.example.votecommentservice.entity.Comment;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CommentDTO {

    private Long id;
    private Long ideaId;
    private String userId;
    private String text;

    public CommentDTO(Comment comment) {
        this.id = comment.getId();
        this.ideaId = comment.getIdeaId();
        this.userId = comment.getUserId();
        this.text = comment.getText();
    }
}
