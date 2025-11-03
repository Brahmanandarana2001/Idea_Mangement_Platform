package com.example.votecommentservice.dto;

import com.example.votecommentservice.entity.Vote;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VoteDTO {

    private Long id;
    private Long ideaId;
    private String userId;
    private int value;

    public VoteDTO(Vote vote) {
        this.id = vote.getId();
        this.ideaId = vote.getIdeaId();
        this.userId = vote.getUserId();
        this.value = vote.getValue();
    }
}
