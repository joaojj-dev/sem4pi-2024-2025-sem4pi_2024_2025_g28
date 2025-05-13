package eapli.shodrone.customermanagement.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.infrastructure.authz.domain.model.Role;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;

import java.io.Serializable;

@Embeddable
public class CustomerStatus implements ValueObject, Serializable {

    private static final long SerivalVersionUID = 1L;
    private final String statusName;

    private CustomerStatus(final String statusName) {
        Preconditions.nonEmpty(statusName);
        this.statusName = statusName;
    }

    protected CustomerStatus() {
        this.statusName = null;
    }

    public String toString() {
        return this.statusName;
    }

    public static CustomerStatus valueOf(final String statusName) {
        return new CustomerStatus(statusName);
    }

    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        } else if (!(o instanceof CustomerStatus)) {
            return false;
        } else {
            CustomerStatus other = (CustomerStatus) o;
            if (!other.canEqual(this)) {
                return false;
            } else {
                Object this$statusName = this.statusName;
                Object other$statusName = other.statusName;
                if (this$statusName == null) {
                    if (other$statusName != null) {
                        return false;
                    }
                } else if (!this$statusName.equals(other$statusName)) {
                    return false;
                }

                return true;
            }
        }
    }

    protected boolean canEqual(final Object other) {
        return other instanceof Role;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Object $statusName = this.statusName;
        result = result * 59 + ($statusName == null ? 43 : $statusName.hashCode());
        return result;
    }

}

