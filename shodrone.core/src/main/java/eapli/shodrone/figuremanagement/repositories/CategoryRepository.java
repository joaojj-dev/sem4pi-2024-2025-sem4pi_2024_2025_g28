package eapli.shodrone.figuremanagement.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import eapli.shodrone.figuremanagement.domain.Category;

import java.util.Optional;

public interface CategoryRepository extends DomainRepository<String, Category> {
    boolean existsByName(String name);
    Iterable<Category> findActiveCategories();
    Optional<Category> findById(String id); // Add this method
    Iterable<Category> findAll();
    Iterable<Category> findInactiveCategories();
}