package com.rateify.domain;

import com.rateify.data.AuditRepository;
import com.rateify.model.Audit;
import com.rateify.model.AuditAction;
import com.rateify.model.User;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class AuditServiceTest {

    @Autowired
    AuditService service;

    @MockBean
    AuditRepository repository;

    @Test
    void shouldFindAllAudits() {
        List<Audit> audits = new ArrayList<>();
        audits.add(makeAudit());
        Mockito.when(repository.findAll()).thenReturn(audits);
        List<Audit> actual = service.findAll();
        System.out.println(actual.get(0));
        assertEquals(audits.size(), actual.size());
    }

    @Test
    void shouldFindAuditById() {
        Audit audit = makeAudit();
        audit.setAuditId(1);

        Mockito.when(repository.findBtId(1)).thenReturn(audit);
        Audit actual = service.findById(audit.getAuditId());
        assertEquals(1, actual.getAuditId());
        assertEquals(2, actual.getUserId());
    }

    @Test
    void shouldAddValidAudit() {
        Audit audit = makeAudit();
        audit.setAuditId(0);
        Result<Audit> expected = new Result<>();
        expected.setPayload(audit);

        Mockito.when(repository.add(audit)).thenReturn(expected.getPayload());

        Result<Audit> actual = service.add(audit);

        assertTrue(actual.isSuccess());
        assertEquals(expected.getPayload(), actual.getPayload());
        assertEquals(2, actual.getPayload().getUserId());
    }

    @Test
    void shouldNotAddInvalidAudit() {
        Audit audit = makeAudit();
        Result<Audit> expected = new Result<>();
        expected.setPayload(audit);

        Mockito.when(repository.add(audit)).thenReturn(expected.getPayload());

        Result<Audit> actual = service.add(audit);

        assertFalse(actual.isSuccess());
        assertNull(actual.getPayload());
        assertEquals("auditId cannot be set for add operation", actual.getErrorMessages().get(0));
    }

    @Test
    void shouldNotAddInvalidDateAudit() {
        Audit audit = makeAudit();
        audit.setAuditId(0);
        audit.setAuditedOn(null);
        Result<Audit> expected = new Result<>();
        expected.setPayload(audit);

        Mockito.when(repository.add(audit)).thenReturn(expected.getPayload());
        Result<Audit> actual = service.add(audit);

        assertFalse(actual.isSuccess());
        assertNull(actual.getPayload());
        assertEquals("AuditedOn timestamp is required.", actual.getErrorMessages().get(0));
    }

    @Test
    void shouldUpdateValidAudit() {
        Audit audit = makeAudit();

        Mockito.when(repository.update(audit)).thenReturn(true);
        Result<Audit> actual = service.update(audit);

        assertTrue(actual.isSuccess());
        assertNull(actual.getPayload());
    }

    @Test
    void shouldNotUpdateInvalidAuditId() {
        Audit audit = makeAudit();
        audit.setAuditId(0);

        Mockito.when(repository.update(audit)).thenReturn(false);
        Result<Audit> actual = service.update(audit);

        assertFalse(actual.isSuccess());
        assertNull(actual.getPayload());
        assertEquals("auditId must be set for update operation", actual.getErrorMessages().get(0));
    }

    @Test
    void shouldNotUpdateUnknownAuditId() {
        Audit audit = makeAudit();
        audit.setAuditId(5);

        Mockito.when(repository.update(audit)).thenReturn(false);
        Result<Audit> actual = service.update(audit);

        assertFalse(actual.isSuccess());
        assertNull(actual.getPayload());
        assertEquals("auditId: 5 does not exist", actual.getErrorMessages().get(0));
    }

    @Test
    void shouldDeleteValidAuditById() {
        boolean expected = true;
        Mockito.when(repository.deleteById(1)).thenReturn(expected);

        boolean actual = service.deleteById(1);

        assertEquals(expected, actual);
    }

    @Test
    void shouldNotDeleteInvalidAuditById() {
        boolean expected = false;
        Mockito.when(repository.deleteById(6)).thenReturn(expected);

        boolean actual = service.deleteById(6);

        assertEquals(expected, actual);
    }

    Audit makeAudit() {
        Audit audit = new Audit();
        audit.setAuditId(1);
        audit.setAuditedOn(LocalDateTime.now());
        audit.setAction(AuditAction.EDIT);
        audit.setMessage("Testing audit service");
        audit.setUserId(2);
        audit.setReviewId(3);
        return audit;
    }
}