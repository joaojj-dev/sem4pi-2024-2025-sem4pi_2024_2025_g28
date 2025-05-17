package eapli.shodrone.figuremanagement.domain;

import eapli.shodrone.customermanagement.domain.Customer;
import jakarta.persistence.*;
import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.domain.model.DomainEntities;
import eapli.framework.validations.Preconditions;

import java.io.Serializable;
import java.time.LocalDate;

@Entity
public class Figure implements AggregateRoot<Long>, Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Customer customer;

    @Column
    private String categoryName;

    @Column
    private String version;

    @Column
    private Description description;

    @Column
    private Code code;

    @Column
    private boolean isPublic;

    @Column
    private boolean isDecommissioned = false;

    @Column
    private LocalDate decommissionedDate;

    public Figure(final Category category, final Description description, final Code code, final String version, final boolean isPublic, final Customer customer) {
        Preconditions.noneNull(category, description, code, version, "All fields must be filled.");
        this.categoryName = category.name();
        this.description = description;
        this.code = code;
        this.version = version;
        this.isPublic = isPublic;
        this.customer = customer;
    }

    public Customer customer() {
        return customer;
    }

    protected Figure() {
        // for ORM
    }

    public Long id() {
        return id;
    }

    public String categoryName() {
        return categoryName;
    }

    public Description description() {
        return description;
    }

    public Code code() {
        return code;
    }

    public String version() {
        return version;
    }

    public void setPublic(boolean isPublic) {
        this.isPublic = isPublic;
    }

    public boolean isPublic() {
        return isPublic;
    }

    public boolean isDecommissioned() {
        return isDecommissioned;
    }

    public LocalDate decommissionedDate() {
        return decommissionedDate;
    }

    public void decommission() {
        this.isDecommissioned = true;
        this.decommissionedDate = LocalDate.now();
    }

    @Override
    public boolean equals(final Object o) {
        return DomainEntities.areEqual(this, o);
    }

    @Override
    public int hashCode() {
        return DomainEntities.hashCode(this);
    }

    @Override
    public boolean sameAs(Object other) {
        return DomainEntities.areEqual(this, other);
    }

    @Override
    public Long identity() {
        return this.id;
    }
}