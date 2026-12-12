package leave.service;

import leave.domain.*;
import leave.policy.LeavePolicy;
import leave.repository.AttendanceRepository;
import leave.repository.EmployeeRepository;
import leave.repository.LeaveBalanceRepository;
import leave.repository.LeaveRequestRepository;

import java.time.LocalDate;

public class LeaveService {
    private final EmployeeRepository employeeRepository;
    private final LeaveRequestRepository requestRepository;
    private final LeaveBalanceRepository balanceRepository;
    private final AttendanceRepository attendanceRepository;
    private final LeavePolicy leavePolicy;

    public LeaveService(EmployeeRepository employeeRepository, LeaveRequestRepository requestRepository, LeaveBalanceRepository balanceRepository, AttendanceRepository attendanceRepository, LeavePolicy leavePolicy) {
        this.employeeRepository = employeeRepository;
        this.requestRepository = requestRepository;
        this.balanceRepository = balanceRepository;
        this.attendanceRepository = attendanceRepository;
        this.leavePolicy = leavePolicy;
    }

    private Employee findEmployee(String id){
        Employee employee = employeeRepository.findById(id);
        if (employee == null){
            throw new IllegalArgumentException("사번"+id+"인 직원을 찾을수 없습니다.");
        }
        return employee;
    }

    private LeaveRequest findRequest(long id){
        LeaveRequest request = requestRepository.findById(id);
        if (request == null){
            throw new IllegalArgumentException("신청번호 "+ id +"를 찾을수 없습니다.");
        }
        return request;
    }

    private LeaveBalance findBalance(Employee e, int year){
        LeaveBalance balance = balanceRepository.findByEmployeeAndYear(e, year);
        if (balance == null){
            throw new IllegalArgumentException(year +"년 연차가 부여되지 않았습니다.");
        }
        return balance;
    }

    public void registerEmployee(Employee employee){
        employeeRepository.save(employee);
        attendanceRepository.save(new AttendanceRecord(employee));
    }

    public void registerAbsence(String employeeId, LocalDate date){
        Employee employee = findEmployee(employeeId);
        AttendanceRecord record = attendanceRepository.findByEmployee(employee);
        record.addAbsence(date);
    }

    public void grantAnnualLeave(int year){
        LocalDate baseDate = LocalDate.of(year,1,1);
        for (Employee employee : employeeRepository.findAll()){
            if (balanceRepository.findByEmployeeAndYear(employee, year) != null){
                continue;
            }
            AttendanceRecord record = attendanceRepository.findByEmployee(employee);
            double days = leavePolicy.calculateAnnualLeave(employee, record, baseDate);
            balanceRepository.save(new LeaveBalance(employee, year, days));
        }
    }

    public LeaveRequest apply(String applicantId, LeaveType type, LocalDate startDate, LocalDate endDate, String reason){
        Employee applicant = findEmployee(applicantId);
        LeaveRequest request = new LeaveRequest(applicant, type, startDate, endDate, reason);
        if (request.isDeductible()){
            LeaveBalance balance = findBalance(applicant, startDate.getYear());
            if (!balance.canUse(request.getUsedDays())){
                throw new IllegalArgumentException("예외입니다.");
            }
        }
        requestRepository.save(request);
        return request;
    }

    public void cancel(long requestId, String requesterId){
        LeaveRequest request = findRequest(requestId);
        Employee requester = findEmployee(requesterId);
        boolean wasApproved = request.getStatus() == RequestStatus.APPROVED;
        request.cancel(requester);
        if (wasApproved && request.isDeductible()){
            LeaveBalance balance = findBalance(request.getApplicant(), request.getStartDate().getYear());
            balance.restore(request.getUsedDays());
        }
    }


}
