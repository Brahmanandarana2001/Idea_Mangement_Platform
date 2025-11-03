package com.example.ideaservice.repository;

import com.example.ideaservice.entity.Idea;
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
import java.util.Optional;

@Repository
public class JdbcIdeaRepository implements IdeaRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private final RowMapper<Idea> ideaRowMapper = new RowMapper<Idea>() {
        @Override
        public Idea mapRow(ResultSet rs, int rowNum) throws SQLException {
            return new Idea(
                    rs.getLong("id"),
                    rs.getString("title"),
                    rs.getString("description"),
                    rs.getString("created_by"),
                    rs.getString("status")
            );
        }
    };

    @Override
    public Idea save(Idea idea) {
        if (idea.getId() == null) {
            KeyHolder keyHolder = new GeneratedKeyHolder();
            jdbcTemplate.update(connection -> {
                PreparedStatement ps = connection.prepareStatement("INSERT INTO ideas (title, description, created_by, status) VALUES (?, ?, ?, ?)", Statement.RETURN_GENERATED_KEYS);
                ps.setString(1, idea.getTitle());
                ps.setString(2, idea.getDescription());
                ps.setString(3, idea.getCreatedBy());
                ps.setString(4, idea.getStatus());
                return ps;
            }, keyHolder);
            idea.setId(keyHolder.getKey().longValue());
        } else {
            jdbcTemplate.update("UPDATE ideas SET title = ?, description = ?, created_by = ?, status = ? WHERE id = ?",
                    idea.getTitle(), idea.getDescription(), idea.getCreatedBy(), idea.getStatus(), idea.getId());
        }
        return idea;
    }

    @Override
    public Page<Idea> findAll(Pageable pageable) {
        String sql = "SELECT * FROM ideas LIMIT ? OFFSET ?";
        List<Idea> ideas = jdbcTemplate.query(sql, ideaRowMapper, pageable.getPageSize(), pageable.getOffset());
        long total = jdbcTemplate.queryForObject("SELECT count(*) FROM ideas", Long.class);
        return new PageImpl<>(ideas, pageable, total);
    }

    @Override
    public Optional<Idea> findById(Long id) {
        try {
            Idea idea = jdbcTemplate.queryForObject("SELECT * FROM ideas WHERE id = ?", ideaRowMapper, id);
            return Optional.of(idea);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public void deleteById(Long id) {
        jdbcTemplate.update("DELETE FROM ideas WHERE id = ?", id);
    }
}
