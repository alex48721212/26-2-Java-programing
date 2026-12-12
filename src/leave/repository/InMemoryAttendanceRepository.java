package leave.repository;
import leave.domain.AttendanceRecord;
import leave.domain.Employee;

import java.util.HashMap;
import java.util.Map;

public class InMemoryAttendanceRepository implements AttendanceRepository{
    private final Map<String, AttendanceRecord> store = new HashMap<>();

    @Override
    public void save(AttendanceRecord record) {
        store.put(record.getEmployee().getId(),record);
    }

    @Override
    public AttendanceRecord findByEmployee(Employee employee) {
        return store.get(employee.getId());
    }
}
