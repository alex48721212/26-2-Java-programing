package leave.repository;

import leave.domain.Employee;
import leave.domain.LeaveRequest;

import java.util.List;

public interface LeaveRequestRepository {
    void save(LeaveRequest request);
    LeaveRequest findById(long id);
    List<LeaveRequest> findByApplicant(Employee applicant);
    List<LeaveRequest> findAll();
}
