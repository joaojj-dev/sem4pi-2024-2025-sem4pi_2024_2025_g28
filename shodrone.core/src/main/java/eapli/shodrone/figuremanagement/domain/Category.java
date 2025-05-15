package eapli.shodrone.figuremanagement.domain;

import jakarta.persistence.*;
import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.domain.model.DomainEntities;
import eapli.framework.validations.Preconditions;

import java.io.Serializable;

@Entity
public class Category implements AggregateRoot<String>, Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    private String name;

    @Column
    private boolean status;

    public Category(final String name) {
        Preconditions.noneNull(name, "Name is required");
        if (name.trim().isEmpty()) {
            throw new IllegalArgumentException("Category name cannot be empty");
        }
        this.name = name.trim();
        this.status = false; // Always set status to inactive
    }

    protected Category() {}

    public String name() {
        return name;
    }

    public boolean status() {
        return status;
    }

    public void setName(final String newName) {
        Preconditions.noneNull(newName, "Name is required");
        if (newName.trim().isEmpty()) {
            throw new IllegalArgumentException("Category name cannot be empty");
        }
        this.name = newName.trim();
    }

    public void setStatus(final boolean newStatus) {
        this.status = newStatus;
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
    public String identity() {
        return this.name;
    }

    @Override
    public String toString() {
        return "Category: " +
                "\n  Name: '" + name + '\'' +
                "\n  Status: " + status;
    }
}