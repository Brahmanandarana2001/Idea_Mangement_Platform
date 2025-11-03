package com.example.analyticsservice.service;

import com.example.analyticsservice.dto.TrendingIdeaDTO;

import com.example.analyticsservice.dto.LeaderboardDTO;
import com.example.analyticsservice.dto.TrendingIdeaDTO;

import java.util.List;

public interface AnalyticsService {

    List<TrendingIdeaDTO> getTrendingIdeas();

    List<LeaderboardDTO> getLeaderboard();
}
