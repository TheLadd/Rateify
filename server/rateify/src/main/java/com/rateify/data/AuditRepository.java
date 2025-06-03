package com.rateify.data;

import com.rateify.model.Audit;

import java.util.List;

public interface AuditRepository {
    List<Audit> findAll();

    Audit findBtId(int auditId);

    Audit add(Audit audit);

    boolean update(Audit audit);

    boolean deleteById(int auditId);
}
