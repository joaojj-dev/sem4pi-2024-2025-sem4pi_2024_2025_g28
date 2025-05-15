package eapli.shodrone.persistence.impl.inmemory;

import eapli.framework.infrastructure.repositories.impl.inmemory.InMemoryDomainRepository;
import eapli.shodrone.figuremanagement.domain.Category;
import eapli.shodrone.figuremanagement.repositories.CategoryRepository;

public class InMemoryCategoryRepository extends InMemoryDomainRepository<Category, String> implements CategoryRepository {

    static {
        InMemoryInitializer.init();
    }
    @Override
    public Iterable<Category> findActiveCategories() {
        return match(Category::status);
    }
    @Override
    public boolean existsByName(String name) {
        return findById(name).isPresent();
    }
    @Override
    public Iterable<Category> findInactiveCategories() {
        return match(c -> !c.status());
    }

}