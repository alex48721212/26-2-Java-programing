package leave.repository;
import leave.domain.AttendanceRecord;
import leave.domain.Employee;

public interface AttendanceRepository {
    void save(AttendanceRecord record);
    AttendanceRecord findByEmployee(Employee employee);
}
