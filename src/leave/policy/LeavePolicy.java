package leave.policy;

import leave.domain.AttendanceRecord;
import leave.domain.Employee;
import java.time.LocalDate;

public interface LeavePolicy {
    double calculateAnnualLeave (Employee employee, AttendanceRecord record, LocalDate baseDate);
}
