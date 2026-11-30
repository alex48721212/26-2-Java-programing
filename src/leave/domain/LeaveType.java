package leave.domain;

public enum LeaveType {
    ANNUAL("연차",1.0,true),
    HALF_AM("오전 반차",0.5,true),
    HALF_PM("오후 반차",0.5,true),
    SICK("병가",1.0,false);

    private final String label;
    private final double unit;
    private final boolean deductible;

    LeaveType(String label,double unit,boolean deductible){
        this.label = label;
        this.unit = unit;
        this.deductible = deductible;
    }

    public String getLabel(){
        return label;
    }

    public double getUnit(){
        return unit;
    }

    public boolean isDeductible(){
        return deductible;
    }
}
