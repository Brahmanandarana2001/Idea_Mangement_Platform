package com.example.analyticsservice.service;

import com.example.analyticsservice.dto.IdeaDTO;
import com.example.analyticsservice.dto.LeaderboardDTO;
import com.example.analyticsservice.dto.TrendingIdeaDTO;
import com.example.analyticsservice.exception.AnalyticsException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ZSetOperations;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class AnalyticsServiceImpl implements AnalyticsService {

    @Autowired
    private RedisTemplate<String, String> redisTemplate;

    @Autowired
    private RestTemplate restTemplate;

    @Override
    public List<TrendingIdeaDTO> getTrendingIdeas() {
        Set<ZSetOperations.TypedTuple<String>> trendingIdeas = redisTemplate.opsForZSet().reverseRangeWithScores("trending_ideas", 0, 9);
        if (trendingIdeas == null) {
            return List.of();
        }
        return trendingIdeas.stream()
                .map(tuple -> new TrendingIdeaDTO(Long.parseLong(tuple.getValue()), tuple.getScore()))
                .collect(Collectors.toList());
    }

    @Override
    public List<LeaderboardDTO> getLeaderboard() {
        try {
            ResponseEntity<List<IdeaDTO>> response = restTemplate.exchange(
                    "http://idea-service/ideas",
                    HttpMethod.GET,
                    null,
                    new ParameterizedTypeReference<List<IdeaDTO>>() {
                    }
            );
            List<IdeaDTO> ideas = response.getBody();
            if (ideas == null) {
                return List.of();
            }
            Map<String, Long> leaderboardMap = ideas.stream()
                    .filter(idea -> "APPROVED".equals(idea.getStatus()))
                    .collect(Collectors.groupingBy(IdeaDTO::getCreatedBy, Collectors.counting()));

            return leaderboardMap.entrySet().stream()
                    .map(entry -> new LeaderboardDTO(entry.getKey(), entry.getValue()))
                    .collect(Collectors.toList());
        } catch (Exception e) {
            throw new AnalyticsException("Error fetching leaderboard data");
        }
    }
}
