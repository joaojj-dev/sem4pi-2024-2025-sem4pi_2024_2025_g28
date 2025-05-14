package eapli.shodrone.persistence.impl.inmemory;

import eapli.framework.infrastructure.repositories.impl.inmemory.InMemoryDomainRepository;
import eapli.shodrone.figuremanagement.domain.Figure;
import eapli.shodrone.figuremanagement.repositories.FigureRepository;

import java.util.List;
import java.util.stream.StreamSupport;

public class InMemoryFigureRepository extends InMemoryDomainRepository<Figure, String> implements FigureRepository {

    @Override
    public boolean existsByCategoryName(String categoryName) {
        return StreamSupport.stream(match(e -> e.categoryName().equals(categoryName)).spliterator(), false)
                .findFirst()
                .isPresent();
    }

    @Override
    public List<Figure> findAllActive() {
        return StreamSupport.stream(match(Figure::isPublic).spliterator(), false)
                .collect(java.util.stream.Collectors.toList());
    }
}