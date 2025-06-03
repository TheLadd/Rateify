package com.rateify.data;

import com.rateify.data.mappers.AuditMapper;
import com.rateify.model.Audit;
import jdk.jfr.Registered;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Repository
public class AuditJdbcRepository implements AuditRepository{

    private final JdbcTemplate jdbcTemplate;

    public AuditJdbcRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    @Override
    public List<Audit> findAll() {
        final String sql = "select audit_id, audit_action_id, user_id, review_id, message, audited_on " +
                "from audit limit 1000;";
        return jdbcTemplate.query(sql, new AuditMapper());
    }

    @Override
    public Audit findBtId(int auditId) {
        final String sql = "select audit_id, audit_action_id, user_id, review_id, message, audited_on " +
                "from audit where audit_id = ?;";

        return jdbcTemplate.query(sql, new AuditMapper(), auditId).stream()
                .findFirst().orElse(null);
    }

    @Override
    public Audit add(Audit audit) {
        final String sql = "insert into audit (audit_action_id, user_id, review_id, message, audited_on) " +
                "values (?,?,?,?,?);";

        KeyHolder keyHolder = new GeneratedKeyHolder();
        int rowsAffected = jdbcTemplate.update(con -> {
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, audit.getAction().getId());
            ps.setInt(2, audit.getUserId());
            ps.setInt(3, audit.getReviewId());
            ps.setString(4, audit.getMessage());
            ps.setTimestamp(5, Timestamp.valueOf(audit.getAuditedOn()));
            return ps;
        }, keyHolder);

        if (rowsAffected <= 0) return null;

        audit.setAuditId(keyHolder.getKey().intValue());
        return audit;
    }

    @Override
    public boolean update(Audit audit) {
        final String sql = "update audit set " +
                "message = ?, " +
                "audit_action_id = ?," +
                "audited_on ? " +
                "where audit_id = ?;";

        return jdbcTemplate.update(sql,
                audit.getMessage(),
                audit.getAction(),
                audit.getAuditedOn().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))) > 0;
    }

    @Override
    public boolean deleteById(int auditId) {
        return jdbcTemplate.update("delete from audit where audit_id = ?;", auditId) > 0;
    }


}
