package leave.repository;
import leave.domain.Employee;
import leave.domain.LeaveRequest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InMemoryLeaveRequestRepository implements LeaveRequestRepository{
    private final Map<Long, LeaveRequest> store = new HashMap<>();

    @Override
    public void save(LeaveRequest request) {
        store.put(request.getId(), request);
    }

    @Override
    public LeaveRequest findById(long id) {
        return store.get(id);
    }

    @Override
    public List<LeaveRequest> findByApplicant(Employee applicant) {
        List<LeaveRequest> result = new ArrayList<>();
        for (LeaveRequest request : store.values()) {
            if (request.getApplicant() == applicant) {
                result.add(request);
            }
        }
        return result;
    }

    @Override
    public List<LeaveRequest> findAll() {
        return new ArrayList<>(store.values());
    }
}
