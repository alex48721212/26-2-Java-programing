package leave.domain;

public class LeaveBalance {
    private final Employee employee;
    private final int year;
    private double totalDays;
    private double usedDays;

    private void checkHalfDayUnit(double days){
        if (days % 0.5 != 0){
            throw new IllegalArgumentException("연차는 0.5일 단위만 가능합니다.");
        }
    }

    public LeaveBalance(Employee employee,int year,double totalDays){
        if (employee == null){
            throw new IllegalArgumentException("직원 정보는 필수입니다.");
        }
        if (totalDays < 0){
            throw new IllegalArgumentException("총 연차는 0 이상이어야 합니다.");
        }
        checkHalfDayUnit(totalDays);
        this.employee = employee;
        this.year = year;
        this.totalDays = totalDays;
        this.usedDays = 0;
    }

    public double getRemaining(){
        return totalDays - usedDays;
    }

    public boolean canUse(double days){
        return days <= getRemaining();
    }

    public void deduct(double days){
        if (days <= 0){
            throw new IllegalArgumentException("차감할 일수는 0보다 커야 합니다.");
        }
        checkHalfDayUnit(days);
        if (!canUse(days)){
            throw new IllegalArgumentException("잔여 연차가 부족합니다. (요청 " + days + "일, 잔여 " + getRemaining() + "일)");
        }
        usedDays += days;
    }

    public void restore(double days){
        if (days <= 0){
            throw new IllegalArgumentException("복구할 일수는 0보다 커야 합니다.");
        }
        checkHalfDayUnit(days);
        if (days > usedDays){
            throw new IllegalArgumentException("사용한 연차보다 많이 복구할 수 없습니다.");
        }
        usedDays -= days;
    }

    public void addMonthlyLeave(){
        if (totalDays + 1 > 11){
            throw new IllegalArgumentException("입사 첫해 월 발생 연차는 최대 11일입니다.");
        }
        totalDays += 1;
    }

    public Employee getEmployee() {
        return employee;
    }

    public int getYear() {
        return year;
    }

    public double getTotalDays() {
        return totalDays;
    }

    public double getUsedDays() {
        return usedDays;
    }

    @Override
    public String toString() {
        return "LeaveBalance{" +
                "employee=" + employee +
                ", year=" + year +
                ", totalDays=" + totalDays +
                ", usedDays=" + usedDays +
                '}';
    }
}
