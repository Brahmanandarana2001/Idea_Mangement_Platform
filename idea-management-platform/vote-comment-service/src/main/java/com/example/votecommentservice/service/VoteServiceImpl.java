package com.example.votecommentservice.service;

import com.example.votecommentservice.dto.VoteDTO;
import com.example.votecommentservice.entity.Vote;
import com.example.votecommentservice.exception.VoteNotFoundException;
import com.example.votecommentservice.repository.VoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class VoteServiceImpl implements VoteService {

    @Autowired
    private VoteRepository voteRepository;

    @Autowired
    private RedisTemplate<String, String> redisTemplate;

    @Override
    public void addVote(VoteDTO voteDTO) {
        Vote vote = new Vote();
        vote.setIdeaId(voteDTO.getIdeaId());
        vote.setUserId(voteDTO.getUserId());
        vote.setValue(voteDTO.getValue());
        voteRepository.save(vote);
        redisTemplate.opsForZSet().incrementScore("trending_ideas", voteDTO.getIdeaId().toString(), voteDTO.getValue());
    }

    @Override
    public void removeVote(Long ideaId, String userId) {
        Vote vote = voteRepository.findByIdeaIdAndUserId(ideaId, userId).orElseThrow(() -> new VoteNotFoundException("Vote not found"));
        voteRepository.deleteById(vote.getId());
        redisTemplate.opsForZSet().incrementScore("trending_ideas", ideaId.toString(), -vote.getValue());
    }
}
