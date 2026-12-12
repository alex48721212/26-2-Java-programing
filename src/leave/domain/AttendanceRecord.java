package leave.domain;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.HashSet;
import java.util.Set;

public class AttendanceRecord {
    private final Employee employee;
    private final Set<LocalDate> absenceDates;

    public AttendanceRecord(Employee employee){
        if (employee == null){
            throw new IllegalArgumentException("직원 정보는 필수입니다.");
        }
        this.employee = employee;
        this.absenceDates = new HashSet<>();
    }

    public void addAbsence(LocalDate date) {
        if (date == null) {
            throw new IllegalArgumentException("날짜 오류입니다.");
        }
        if (date.isBefore(employee.getHireDate())) {
            throw new IllegalArgumentException("입사일 이전 날짜는 결근으로 등록 될 수 없습니다.");
        }
        if (date.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("금일보다 이후의 날짜는 결근으로 등록할수 없습니다.");
        }
        absenceDates.add(date);
    }

    public double getAttendanceRate(LocalDate from, LocalDate to) {
        int workDays = 0;
        int absenceDays = 0;

        for (LocalDate date = from; !date.isAfter(to); date = date.plusDays(1)) {
            DayOfWeek day = date.getDayOfWeek();
            if (day == DayOfWeek.SATURDAY || day == DayOfWeek.SUNDAY) {
                continue;
            }
            workDays++;
            if (absenceDates.contains(date)) {
                absenceDays++;
            }
        }
        if (workDays == 0) {
            return 1.0;
        }
        return (double) (workDays - absenceDays) / workDays;
    }

    public int countPerfectMonths(LocalDate from,LocalDate to){
        int perfectMonths = 0;
        YearMonth end = YearMonth.from(to);
        for (YearMonth month = YearMonth.from(from); !month.isAfter(end); month = month.plusMonths(1)){
            boolean hasAbsence = false;
            for (LocalDate absence : absenceDates){
                if (YearMonth.from(absence).equals(month)){
                    hasAbsence = true;
                    break;
                }
            }
            if (!hasAbsence){
                perfectMonths++;
            }
        }
        return perfectMonths;
    }

    public Employee getEmployee() {
        return employee;
    }
}
