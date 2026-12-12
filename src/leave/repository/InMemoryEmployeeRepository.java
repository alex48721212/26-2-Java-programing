package leave.repository;
import leave.domain.Employee;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InMemoryEmployeeRepository implements EmployeeRepository{
    private final Map<String, Employee> store = new HashMap<>();

    @Override
    public void save(Employee employee) {
        store.put(employee.getId(), employee);
    }

    @Override
    public Employee findById(String id) {
        return store.get(id);
    }

    @Override
    public List<Employee> findAll() {
        return new ArrayList<>(store.values());
    }
}