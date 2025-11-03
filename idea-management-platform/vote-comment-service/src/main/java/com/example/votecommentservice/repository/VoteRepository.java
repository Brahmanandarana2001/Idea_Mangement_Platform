package com.example.votecommentservice.repository;

import com.example.votecommentservice.entity.Vote;

import java.util.Optional;

public interface VoteRepository {

    Vote save(Vote vote);

    Optional<Vote> findByIdeaIdAndUserId(Long ideaId, String userId);

    void deleteById(Long id);
}
