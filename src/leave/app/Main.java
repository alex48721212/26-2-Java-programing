package leave.app;
import leave.domain.Employee;
import leave.domain.Position;
import leave.domain.RequestStatus;

import java.time.LocalDate;
import java.util.stream.StreamSupport;

public class Main {
    public static void main(String[] args){
//        System.out.println(RequestStatus.PENDING.canChangeTo(RequestStatus.APPROVED));
        Employee a = new Employee("E001","유영재","개발팀", Position.TEAM_LEADER, LocalDate.of(2015,3,1),null);
        Employee b = new Employee("E002","전기훈","개발팀", Position.STAFF, LocalDate.of(2020,2,1),a);
        Employee c = new Employee("E003","원준형","개발팀", Position.STAFF, LocalDate.of(2026,6,1),a);
        System.out.println(a.getYearsOfService(LocalDate.of(2027,1,1)));
        System.out.println(b.getYearsOfService(LocalDate.of(2027,1,1)));
        System.out.println(c.getYearsOfService(LocalDate.of(2027,1,1)));
        System.out.println(a.isApprover());
        System.out.println(b.isApprover());
        System.out.println(a.isManagerOf(b));
        System.out.println(b.isManagerOf(c));
        System.out.println(a);
    }
}
