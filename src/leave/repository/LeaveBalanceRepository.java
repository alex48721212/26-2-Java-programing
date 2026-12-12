package leave.repository;
import leave.domain.Employee;
import leave.domain.LeaveBalance;

public interface LeaveBalanceRepository {
    void save(LeaveBalance balance);
    LeaveBalance findByEmployeeAndYear(Employee employee, int year);
}
