package eapli.shodrone.persistence.impl.jpa;

import eapli.shodrone.Application;
import eapli.shodrone.figuremanagement.domain.Category;
import eapli.shodrone.figuremanagement.repositories.CategoryRepository;
import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;

import jakarta.persistence.TypedQuery;

public class JpaCategoryRepository extends JpaAutoTxRepository<Category, String, String> implements CategoryRepository {

    public JpaCategoryRepository(final TransactionalContext autoTx) {
        super(autoTx, "name");
    }

    public JpaCategoryRepository(final String puname) {
        super(puname, Application.settings().getExtendedPersistenceProperties(), "name");
    }

    @Override
    public boolean existsByName(String name) {
        final TypedQuery<Long> query = entityManager().createQuery(
                "SELECT COUNT(c) FROM Category c WHERE c.name = :name", Long.class);
        query.setParameter("name", name);
        return query.getSingleResult() > 0;
    }

    @Override
    public Iterable<Category> findActiveCategories() {
        final TypedQuery<Category> query = entityManager().createQuery(
                "SELECT c FROM Category c WHERE c.status = true", Category.class);
        return query.getResultList();
    }
    @Override
    public Iterable<Category> findInactiveCategories() {
        final TypedQuery<Category> query = entityManager().createQuery(
                "SELECT c FROM Category c WHERE c.status = false", Category.class);
        return query.getResultList();
    }

}