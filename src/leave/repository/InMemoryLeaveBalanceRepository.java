package leave.repository;
import leave.domain.Employee;
import leave.domain.LeaveBalance;
import java.util.ArrayList;
import java.util.List;

public class InMemoryLeaveBalanceRepository implements LeaveBalanceRepository{
    private final List<LeaveBalance> store = new ArrayList<>();

    @Override
    public void save(LeaveBalance balance) {
        store.add(balance);
    }

    @Override
    public LeaveBalance findByEmployeeAndYear(Employee employee, int year) {
        for (LeaveBalance balance : store){
            if (balance.getEmployee() == employee && balance.getYear() == year){
                return balance;
            }
        }
        return null;
    }
}
