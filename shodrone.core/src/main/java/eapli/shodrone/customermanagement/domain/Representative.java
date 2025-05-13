package eapli.shodrone.customermanagement.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.domain.model.DomainEntities;
import eapli.framework.general.domain.model.Designation;
import eapli.framework.general.domain.model.EmailAddress;
import eapli.framework.infrastructure.authz.domain.model.Name;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.*;


import java.io.Serializable;

@Entity
public class Representative implements AggregateRoot<Long>, Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long representativeId;

    @Version
    private Long version;

    @Embedded
    private Name name;

    @ManyToOne(fetch = FetchType.LAZY)
    private SystemUser user;

    @ManyToOne(optional = false)
    private Customer customer;

    @Embedded
    private EmailAddress email;

    @Embedded
    private Designation position;

    @Embedded
    private PhoneNumber phoneNumber;

    @Embedded
    private ActiveStatus status;

    public Representative(Customer customer, Name name, EmailAddress email, PhoneNumber phoneNumber, Designation position) {
        Preconditions.noneNull(customer, name, email, phoneNumber, position, "All fields should be filled");
        this.customer = customer;
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.position = position;
        this.status = new ActiveStatus(true);
        this.user = null;
    }

    public Representative() {
    }

    @Override
    public Long identity() {
        return this.representativeId;
    }

    public Customer customer() {
        return this.customer;
    }

    public SystemUser user() {
        return this.user;
    }

    public Name name() {
        return this.name;
    }

    public EmailAddress email() {
        return this.email;
    }

    public PhoneNumber phoneNumber() {
        return this.phoneNumber;
    }

    public Designation position() {
        return this.position;
    }

    public ActiveStatus status() {
        return this.status;
    }

    public void disable() {
        if (this.status.isInactive()) {
            throw new IllegalStateException("The representative is already inactive.");
        }
        this.status = new ActiveStatus(false);
    }

    public void enable() {
        if (this.status.isActive()) {
            throw new IllegalStateException("The representative is already active.");
        }
        this.status = new ActiveStatus(true);
    }

    public boolean isActive() {
        return this.status.isActive();
    }

    public void updateEmail(EmailAddress newEmail) {
        Preconditions.noneNull(newEmail);
        if (this.email.equals(newEmail)) {
            throw new IllegalArgumentException("The new email is the same as the current email.");
        }
        this.email = newEmail;
    }

    public void updatePhoneNumber(PhoneNumber newPhoneNumber) {
        Preconditions.noneNull(newPhoneNumber);
        if (this.phoneNumber.equals(newPhoneNumber)) {
            throw new IllegalArgumentException("The new phone number is the same as the current phone number.");
        }
        this.phoneNumber = newPhoneNumber;
    }

    public void assignUser(SystemUser user) {
        Preconditions.nonNull(user, "User cannot be null");
        this.user = user;
    }


    @Override
    public boolean equals(Object o) {
        return DomainEntities.areEqual(this, o);
    }

    @Override
    public int hashCode() {
        return DomainEntities.hashCode(this);
    }

    @Override
    public boolean sameAs(Object other) {
        Representative otherRepresentative = (Representative) other;
        return ((this.representativeId == otherRepresentative.representativeId)
                && this.name.equals(otherRepresentative.name)
                && this.email.equals(otherRepresentative.email)
                && this.position.equals(otherRepresentative.position));
    }

    public String toString() {
        return String.format("Representative: %d\n  Name: %s\n  Email: %s\n  Position: %s\n  Status: %s",
                representativeId, name.toString(), email.toString(), position.toString(), status.toString());
    }

}
