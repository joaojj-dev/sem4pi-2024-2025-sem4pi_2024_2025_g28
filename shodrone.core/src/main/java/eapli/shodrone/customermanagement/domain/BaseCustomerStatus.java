package eapli.shodrone.customermanagement.domain;

public final class BaseCustomerStatus {
    public static final CustomerStatus DELETED = CustomerStatus.valueOf("DELETED");
    public static final CustomerStatus INFRIGMENT = CustomerStatus.valueOf("INFRIGMENT");
    public static final CustomerStatus CREATED = CustomerStatus.valueOf("CREATED");
    public static final CustomerStatus REGULAR = CustomerStatus.valueOf("REGULAR");
    public static final CustomerStatus VIP = CustomerStatus.valueOf("VIP");

    public static CustomerStatus[] statusValues() {
        return new CustomerStatus[]{DELETED, INFRIGMENT, CREATED, REGULAR, VIP};
    }

}
