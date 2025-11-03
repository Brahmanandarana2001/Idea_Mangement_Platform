package com.example.votecommentservice.repository;

import com.example.votecommentservice.entity.Comment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

@Repository
public class JdbcCommentRepository implements CommentRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private final RowMapper<Comment> commentRowMapper = new RowMapper<Comment>() {
        @Override
        public Comment mapRow(ResultSet rs, int rowNum) throws SQLException {
            return new Comment(
                    rs.getLong("id"),
                    rs.getLong("idea_id"),
                    rs.getString("user_id"),
                    rs.getString("text")
            );
        }
    };

    @Override
    public Comment save(Comment comment) {
        if (comment.getId() == null) {
            KeyHolder keyHolder = new GeneratedKeyHolder();
            jdbcTemplate.update(connection -> {
                PreparedStatement ps = connection.prepareStatement("INSERT INTO comments (idea_id, user_id, text) VALUES (?, ?, ?)", Statement.RETURN_GENERATED_KEYS);
                ps.setLong(1, comment.getIdeaId());
                ps.setString(2, comment.getUserId());
                ps.setString(3, comment.getText());
                return ps;
            }, keyHolder);
            comment.setId(keyHolder.getKey().longValue());
        } else {
            jdbcTemplate.update("UPDATE comments SET idea_id = ?, user_id = ?, text = ? WHERE id = ?",
                    comment.getIdeaId(), comment.getUserId(), comment.getText(), comment.getId());
        }
        return comment;
    }

    @Override
    public Page<Comment> findByIdeaId(Long ideaId, Pageable pageable) {
        String sql = "SELECT * FROM comments WHERE idea_id = ? LIMIT ? OFFSET ?";
        List<Comment> comments = jdbcTemplate.query(sql, commentRowMapper, ideaId, pageable.getPageSize(), pageable.getOffset());
        long total = jdbcTemplate.queryForObject("SELECT count(*) FROM comments WHERE idea_id = ?", Long.class, ideaId);
        return new PageImpl<>(comments, pageable, total);
    }
}
