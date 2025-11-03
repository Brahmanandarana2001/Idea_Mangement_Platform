package com.example.votecommentservice.repository;

import com.example.votecommentservice.entity.Vote;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Optional;

@Repository
public class JdbcVoteRepository implements VoteRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private final RowMapper<Vote> voteRowMapper = new RowMapper<Vote>() {
        @Override
        public Vote mapRow(ResultSet rs, int rowNum) throws SQLException {
            return new Vote(
                    rs.getLong("id"),
                    rs.getLong("idea_id"),
                    rs.getString("user_id"),
                    rs.getInt("value")
            );
        }
    };

    @Override
    public Vote save(Vote vote) {
        if (vote.getId() == null) {
            KeyHolder keyHolder = new GeneratedKeyHolder();
            jdbcTemplate.update(connection -> {
                PreparedStatement ps = connection.prepareStatement("INSERT INTO votes (idea_id, user_id, value) VALUES (?, ?, ?)", Statement.RETURN_GENERATED_KEYS);
                ps.setLong(1, vote.getIdeaId());
                ps.setString(2, vote.getUserId());
                ps.setInt(3, vote.getValue());
                return ps;
            }, keyHolder);
            vote.setId(keyHolder.getKey().longValue());
        } else {
            jdbcTemplate.update("UPDATE votes SET idea_id = ?, user_id = ?, value = ? WHERE id = ?",
                    vote.getIdeaId(), vote.getUserId(), vote.getValue(), vote.getId());
        }
        return vote;
    }

    @Override
    public Optional<Vote> findByIdeaIdAndUserId(Long ideaId, String userId) {
        try {
            Vote vote = jdbcTemplate.queryForObject("SELECT * FROM votes WHERE idea_id = ? AND user_id = ?", voteRowMapper, ideaId, userId);
            return Optional.of(vote);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public void deleteById(Long id) {
        jdbcTemplate.update("DELETE FROM votes WHERE id = ?", id);
    }
}
