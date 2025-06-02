package com.rateify.data.mappers;

import com.rateify.model.Audit;
import com.rateify.model.AuditAction;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class AuditMapper implements RowMapper<Audit> {
    @Override
    public Audit mapRow(ResultSet rs, int rowNum) throws SQLException {
        Audit audit = new Audit();
        audit.setAuditId(rs.getInt("audit_id"));
        audit.setReviewId(rs.getInt("review_id"));
        audit.setUserId(rs.getInt("user_id"));
        audit.setMessage(rs.getString("message"));
        audit.setAction(AuditAction.findById(rs.getInt("audit_action_id")));
        audit.setUpdatedAt(LocalDateTime.parse(rs.getDate("audited_on").toString(), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));

        return audit;
    }
}
