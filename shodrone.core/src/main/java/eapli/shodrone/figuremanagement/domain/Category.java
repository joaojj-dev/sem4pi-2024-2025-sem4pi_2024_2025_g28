package eapli.shodrone.figuremanagement.domain;

import jakarta.persistence.*;
import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.domain.model.DomainEntities;
import eapli.framework.general.domain.model.Designation;
import eapli.framework.validations.Preconditions;

import java.io.Serializable;

@Entity
public class Category implements AggregateRoot<Designation>, Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    private Designation name;


    @Column
    private boolean status;

    public Category(final Designation name) {
        Preconditions.noneNull(name, "Name is required");
        this.name = name;
        this.status = false; // Always set status to inactive
    }

    protected Category() {}

    public Designation name() {
        return name;
    }

    public boolean status() {
        return status;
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
    public Designation identity() {
        return this.name;
    }

    @Override
    public String toString() {
        return "Category: " +
                "\n  Name: '" + name + '\'' +
                "\n  Status: " + status;
    }

    public String getName() {
        return name.toString();
    }
}