package com.rateify.domain;

import com.rateify.data.AuditRepository;
import com.rateify.model.Audit;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuditService {

    private final AuditRepository auditRepository;
    private final ValidationService<Audit> validator = new ValidationService<>();

    public AuditService(AuditRepository auditRepository) {
        this.auditRepository = auditRepository;
    }


    public List<Audit> findAll(){
        return auditRepository.findAll();
    }

    public Audit findById(int auditId) {return auditRepository.findBtId(auditId);}

    public Result<Audit> add(Audit audit) {
        Result<Audit> result = new Result<>();

        if (audit.getAuditId() != 0){
            result.addMessage("auditId cannot be set for add operation", ResultType.INVALID);
            return result;
        }
        //validations api
        validator.validate(audit, result);
        if (!result.isSuccess()) return result;

        audit = auditRepository.add(audit);
        result.setPayload(audit);
        return result;
    }

    public Result<Audit> update(Audit audit) {
        Result<Audit> result = new Result<>();

        if (audit.getAuditId() <= 0) {
            result.addMessage("auditId must be set for update operation", ResultType.INVALID);
            return result;
        }

        //validations api
        validator.validate(audit, result);
        if (!result.isSuccess()) return result;

        if (!auditRepository.update(audit)) {
            result.addMessage(String.format("auditId: %d does not exist", audit.getAuditId()), ResultType.NOT_FOUND);
            return result;
        }
        return result;
    }

    public boolean deleteById(int auditId) {
        return auditRepository.deleteById(auditId);
    }

}
