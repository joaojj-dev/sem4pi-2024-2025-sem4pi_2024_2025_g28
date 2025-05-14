package eapli.shodrone.figuremanagement.domain;

import jakarta.persistence.*;
import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.domain.model.DomainEntities;
import eapli.framework.validations.Preconditions;

import java.io.Serializable;

@Entity
public class Figure implements AggregateRoot<String>, Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    private String categoryName;

    @Column
    private String version;

    @Column
    private Description description;

    @Column
    private Code code;

    public Figure(final Category category, final Description description, final Code code, final String version) {
        Preconditions.noneNull(category, description, code, version, "All fields must be filled.");
        this.categoryName = category.getName();
        this.description = description;
        this.code = code;
        this.version = version;
    }

    protected Figure() {
        // for ORM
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
        return this.categoryName;
    }

    @Override
    public String toString() {
        return "Figure:" +
                "\n  Category Name: '" + categoryName + '\'' +
                "\n  Description: '" + description + '\'' +
                "\n  Code: '" + code + '\'' +
                "\n  Version: '" + version + '\'';
    }
}