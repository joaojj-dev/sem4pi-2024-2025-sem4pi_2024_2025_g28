package eapli.shodrone.persistence.impl.jpa;

import eapli.shodrone.Application;
import eapli.shodrone.figuremanagement.domain.Figure;
import eapli.shodrone.figuremanagement.repositories.FigureRepository;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;

import jakarta.persistence.TypedQuery;
import java.util.List;

public class JpaFigureRepository extends JpaAutoTxRepository<Figure, Long, Long> implements FigureRepository {

    public JpaFigureRepository(String persistenceUnitName) {
        super(persistenceUnitName, Application.settings().getExtendedPersistenceProperties(), "id");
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
                "SELECT f FROM Figure f WHERE f.isPublic = true AND f.isDecommissioned = false", Figure.class);
        return query.getResultList();
    }

    @Override
    public List<Figure> searchFigures(String category, String keyword) {
        String jpql = "SELECT f FROM Figure f WHERE f.isDecommissioned = false AND " +
                "(:keyword IS NULL OR " +
                "LOWER(f.categoryName) LIKE CONCAT('%', LOWER(:keyword), '%') OR " +
                "LOWER(CAST(f.code AS string)) LIKE CONCAT('%', LOWER(:keyword), '%') OR " +
                "LOWER(CAST(f.description AS string)) LIKE CONCAT('%', LOWER(:keyword), '%') OR " +
                "LOWER(f.version) LIKE CONCAT('%', LOWER(:keyword), '%')" +
                ")";
        return entityManager().createQuery(jpql, Figure.class)
                .setParameter("keyword", keyword == null || keyword.isBlank() ? null : keyword)
                .getResultList();
    }

    @Override
    public boolean existsDuplicate(String categoryName, String code, String description, String version) {
        final String jpql = "SELECT COUNT(f) FROM Figure f WHERE " +
                "f.categoryName = :categoryName AND " +
                "f.code.code = :code AND " +
                "f.description.description = :description AND " +
                "f.version = :version";
        Long count = entityManager().createQuery(jpql, Long.class)
                .setParameter("categoryName", categoryName)
                .setParameter("code", code)
                .setParameter("description", description)
                .setParameter("version", version)
                .getSingleResult();
        return count > 0;
    }
}