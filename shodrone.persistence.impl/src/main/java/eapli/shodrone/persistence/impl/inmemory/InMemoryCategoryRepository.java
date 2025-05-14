package eapli.shodrone.persistence.impl.inmemory;


import eapli.framework.general.domain.model.Designation;
import eapli.framework.infrastructure.repositories.impl.inmemory.InMemoryDomainRepository;
import eapli.shodrone.figuremanagement.domain.Category;
import eapli.shodrone.figuremanagement.repositories.CategoryRepository;

public class InMemoryCategoryRepository extends InMemoryDomainRepository<Category, Designation> implements CategoryRepository {

    static {
        InMemoryInitializer.init();
    }

    @Override
    public boolean existsByName(Designation name) {
        return findById(name).isPresent();
    }
}