package leave.domain;

import javax.print.attribute.standard.Chromaticity;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Employee {
    private final String id;
    private final String name;
    private final String department;
    private final Position position;
    private final LocalDate hireDate;
    private final Employee manager;

    public Employee(String id,String name,String department,Position position,LocalDate hireDate,Employee manager) {
        if (id == null || id.isBlank()){
            throw new IllegalArgumentException("ID는 비어 있을 수 없습니다.");
        }
        if (name == null || name.isBlank()){
            throw new IllegalArgumentException("이름은 비어 있을 수 없습니다.");
        }
        if (hireDate == null){
            throw new IllegalArgumentException("입사일은 필수 입니다.");
        }
        if (hireDate.isAfter(LocalDate.now())){
            throw new IllegalArgumentException("입사일은 미래일 수 없습니다.");
        }
        if (position == null){
            throw new IllegalArgumentException("직급은 필수입니다.");
        }
        this.id = id;
        this.name = name;
        this.department = department;
        this.position = position;
        this.hireDate = hireDate;
        this.manager = manager;
    }
    public int getYearsOfService(LocalDate baseDate){
        return (int) (ChronoUnit.YEARS.between(hireDate, baseDate));
    }
    public boolean isApprover(){
        return position != Position.STAFF;
    }
    public boolean isManagerOf(Employee other){
        return this == other.getManager();
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", department='" + department + '\'' +
                ", position=" + position +
                ", hireDate=" + hireDate +
                ", manager=" + manager +
                '}';
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Position getPosition() {
        return position;
    }

    public String getDepartment() {
        return department;
    }

    public LocalDate getHireDate() {
        return hireDate;
    }

    public Employee getManager() {
        return manager;
    }
}