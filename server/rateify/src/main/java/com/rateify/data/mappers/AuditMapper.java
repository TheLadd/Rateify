package com.rateify.data.mappers;

import com.rateify.model.Audit;
import com.rateify.model.AuditAction;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Date;

public class AuditMapper implements RowMapper<Audit> {
    @Override
    public Audit mapRow(ResultSet rs, int rowNum) throws SQLException {
        Audit audit = new Audit();
        audit.setAuditId(rs.getInt("audit_id"));
        audit.setReviewId(rs.getInt("review_id"));
        audit.setUserId(rs.getInt("user_id"));
        audit.setMessage(rs.getString("message"));
        audit.setAction(AuditAction.findById(rs.getInt("audit_action_id")));
        audit.setAuditedOn(rs.getTimestamp("audited_on").toLocalDateTime());

        return audit;
    }
}
