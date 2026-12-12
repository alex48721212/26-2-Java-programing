package leave.policy;

import leave.domain.AttendanceRecord;
import leave.domain.Employee;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class FiscalYearLeavePolicy implements LeavePolicy {
    @Override
    public double calculateAnnualLeave(Employee employee, AttendanceRecord record, LocalDate baseDate) {
        LocalDate prevStart = baseDate.minusYears(1);
        LocalDate prevEnd = baseDate.minusDays(1);
        LocalDate hireDate = employee.getHireDate();
        int years = employee.getYearsOfService(baseDate);

        if (!hireDate.isBefore(baseDate)) {
            return 0;
        }
        if (!hireDate.isBefore(prevStart)) {
            double attendanceRate = record.getAttendanceRate(hireDate, prevEnd);
            if (attendanceRate >= 0.8) {
                long workedDays = ChronoUnit.DAYS.between(hireDate, baseDate);
                double proportionalLeave = 15 * workedDays / 365.0;
                return Math.ceil(proportionalLeave * 2) / 2.0;
            }
            return record.countPerfectMonths(hireDate, prevEnd);
        }
        double attendanceRate = record.getAttendanceRate(prevStart, prevEnd);
        if (attendanceRate >= 0.8) {
            return Math.min(15 + (years - 1) / 2, 25);
        }
        return record.countPerfectMonths(prevStart, prevEnd);
    }
}
