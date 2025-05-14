package eapli.shodrone.persistence.impl.jpa;

import eapli.shodrone.Application;
import eapli.shodrone.figuremanagement.domain.Figure;
import eapli.shodrone.figuremanagement.repositories.FigureRepository;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;

import jakarta.persistence.TypedQuery;
import java.util.List;

public class JpaFigureRepository extends JpaAutoTxRepository<Figure, String, String> implements FigureRepository {

    public JpaFigureRepository(String persistenceUnitName) {
        super(persistenceUnitName, Application.settings().getExtendedPersistenceProperties(), "categoryName");
    }

    @Override
    public boolean existsByCategoryName(String categoryName) {
        final TypedQuery<Long> query = entityManager().createQuery(
                "SELECT COUNT(f) FROM Figure f WHERE f.categoryName = :categoryName", Long.class);
        query.setParameter("categoryName", categoryName);
        return query.getSingleResult() > 0;
    }

    @Override
    public List<Figure> findAllActive() {
        final TypedQuery<Figure> query = entityManager().createQuery(
                "SELECT f FROM Figure f WHERE f.isPublic = true", Figure.class);
        return query.getResultList();
    }
}