package com.example.votecommentservice.service;

import com.example.votecommentservice.dto.VoteDTO;

public interface VoteService {

    void addVote(VoteDTO voteDTO);

    void removeVote(Long ideaId, String userId);
}
