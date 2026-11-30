package leave.app;
import leave.domain.RequestStatus;

public class Main {
    public static void main(String[] args){
        System.out.println(RequestStatus.PENDING.canChangeTo(RequestStatus.APPROVED));
    }
}
