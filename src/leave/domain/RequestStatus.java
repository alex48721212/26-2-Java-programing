package leave.domain;

public enum RequestStatus {
    PENDING,
    APPROVED,
    REJECTED,
    CANCELED;

    public boolean canChangeTo(RequestStatus next){
        return switch (this){
            case PENDING -> next == APPROVED ||next == REJECTED ||next == CANCELED;
            case APPROVED -> next == CANCELED;
            case REJECTED,CANCELED -> false;
        };
    }
}
