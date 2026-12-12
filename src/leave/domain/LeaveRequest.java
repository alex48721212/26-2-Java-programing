package leave.domain;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class LeaveRequest {
    private static long nextId = 1;

    private final long id;
    private final Employee applicant;
    private final LeaveType type;
    private final LocalDate startDate;
    private final LocalDate endDate;
    private final String reason;
    private RequestStatus status;
    private Employee approver;

    public LeaveRequest(Employee applicant, LeaveType type,LocalDate startDate, LocalDate endDate, String reason) {
        if (applicant== null || type== null || startDate== null || endDate == null){
            throw new IllegalArgumentException("필수 정보가 누락 되었습니다.");
        }
        if (startDate.isBefore(LocalDate.now())){
            throw new IllegalArgumentException("오늘 이전의 날짜는 신청할 수 없습니다.");
        }
        if (startDate.isAfter(endDate)){
            throw new IllegalArgumentException("시작일은 종료일보다 늦을 수 없습니다.");
        }
        if (type.getUnit() == 0.5 && !startDate.equals(endDate)){
            throw new IllegalArgumentException("반차는 하루만 신청할 수 있습니다.");
        }

        this.id = nextId++;
        this.applicant = applicant;
        this.type = type;
        this.startDate = startDate;
        this.endDate = endDate;
        this.reason = reason;
        this.status = RequestStatus.PENDING;
    }

    private void changeStatus(RequestStatus next){
        if (!status.canChangeTo(next)){
            throw new IllegalStateException("현재 상태 ("+status+")에서는 "+next+"(으)로 변경할 수 없습니다.");
        }
        status = next;
    }

    private void checkApprover(Employee approver){
        if (approver == null){
            throw new IllegalArgumentException("결재자 정보가 없습니다.");
        }
        if (approver == applicant){
            throw new IllegalArgumentException("본인 신청은 결재할 수 없습니다.");
        }
        if (!approver.isManagerOf(applicant)){
            throw new IllegalArgumentException("신청자의 상사만 결재할 수 있습니다.");
        }
    }

    public void approve(Employee approver){
        checkApprover(approver);
        changeStatus(RequestStatus.APPROVED);
        this.approver = approver;
    }

    public void reject(Employee approver){
        checkApprover(approver);
        changeStatus(RequestStatus.REJECTED);
        this.approver = approver;
    }

    public void cancel(Employee requester){
        if (requester != applicant){
            throw new IllegalArgumentException("본인 신청만 취소할 수 있습니다.");
        }
        changeStatus(RequestStatus.CANCELED);
    }

    public double getUsedDays(){
        long days = ChronoUnit.DAYS.between(startDate, endDate) + 1;
        return days * type.getUnit();
    }

    public boolean isDeductible(){
        return type.isDeductible();
    }

    public long getId() {
        return id;
    }

    public Employee getApplicant() {
        return applicant;
    }

    public LeaveType getType() {
        return type;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public String getReason() {
        return reason;
    }

    public RequestStatus getStatus() {
        return status;
    }

    public Employee getApprover() {
        return approver;
    }
}