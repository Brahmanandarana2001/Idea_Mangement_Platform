package com.example.approvalservice.repository;

import com.example.approvalservice.entity.Approval;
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
public class JdbcApprovalRepository implements ApprovalRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private final RowMapper<Approval> approvalRowMapper = new RowMapper<Approval>() {
        @Override
        public Approval mapRow(ResultSet rs, int rowNum) throws SQLException {
            return new Approval(
                    rs.getLong("id"),
                    rs.getLong("idea_id"),
                    rs.getString("status")
            );
        }
    };

    @Override
    public Approval save(Approval approval) {
        if (approval.getId() == null) {
            KeyHolder keyHolder = new GeneratedKeyHolder();
            jdbcTemplate.update(connection -> {
                PreparedStatement ps = connection.prepareStatement("INSERT INTO approvals (idea_id, status) VALUES (?, ?)", Statement.RETURN_GENERATED_KEYS);
                ps.setLong(1, approval.getIdeaId());
                ps.setString(2, approval.getStatus());
                return ps;
            }, keyHolder);
            approval.setId(keyHolder.getKey().longValue());
        } else {
            jdbcTemplate.update("UPDATE approvals SET idea_id = ?, status = ? WHERE id = ?",
                    approval.getIdeaId(), approval.getStatus(), approval.getId());
        }
        return approval;
    }

    @Override
    public Optional<Approval> findByIdeaId(Long ideaId) {
        try {
            Approval approval = jdbcTemplate.queryForObject("SELECT * FROM approvals WHERE idea_id = ?", approvalRowMapper, ideaId);
            return Optional.of(approval);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public Page<Approval> findAll(Pageable pageable) {
        String sql = "SELECT * FROM approvals LIMIT ? OFFSET ?";
        List<Approval> approvals = jdbcTemplate.query(sql, approvalRowMapper, pageable.getPageSize(), pageable.getOffset());
        long total = jdbcTemplate.queryForObject("SELECT count(*) FROM approvals", Long.class);
        return new PageImpl<>(approvals, pageable, total);
    }
}
