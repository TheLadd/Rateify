package com.rateify.data;

import com.rateify.model.Audit;
import com.rateify.model.AuditAction;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE)
class AuditJdbcRepositoryTest {

    @Autowired
    AuditJdbcRepository repository;

    @Autowired
    KnownGoodState knownGoodState;

    @BeforeEach
    void setUp() {knownGoodState.set();}

    @Test
    void shouldFindAll() {
        List<Audit> audits = repository.findAll();
        assertNotNull(audits);
    }

    @Test
    void shouldFindAuditById() {
        Audit audit = repository.findBtId(1);
        assertEquals(1, audit.getUserId());
        assertEquals(LocalDateTime.of(2025,06,01,14,27,22), audit.getAuditedOn());
        assertEquals("Great song about yearn-", audit.getMessage());
    }

    @Test
    void shouldAddAnAudit() {
        Audit audit = new Audit();
        audit.setAuditedOn(LocalDateTime.now());
        audit.setAction(AuditAction.CREATE);
        audit.setMessage("Test add audit");
        audit.setUserId(3);
        audit.setReviewId(2);

        audit = repository.add(audit);
        assertEquals(2, audit.getAuditId());
        assertEquals("Test add audit", audit.getMessage());
        assertEquals(AuditAction.CREATE, audit.getAction());
    }

    @Test
    void shouldUpdateAudit() {
        Audit audit = repository.findBtId(2);

        assertNotNull(audit);

        //update
        audit.setAction(AuditAction.EDIT);
        audit.setMessage(audit.getMessage() + " and Test update audit");

        assertTrue(repository.update(audit));
    }

    @Test
    void shouldDeleteAuditById() {
        Audit audit = new Audit();
        audit.setAuditedOn(LocalDateTime.now());
        audit.setAction(AuditAction.CREATE);
        audit.setMessage("Test delete audit");
        audit.setUserId(3);
        audit.setReviewId(2);
        audit = repository.add(audit);

        assertEquals(3,audit.getAuditId());

        assertTrue(repository.deleteById(3));
        assertFalse(repository.deleteById(3));
    }
}