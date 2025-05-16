package eapli.shodrone.persistence.impl.inmemory;

import eapli.framework.infrastructure.repositories.impl.inmemory.InMemoryDomainRepository;
import eapli.shodrone.figuremanagement.domain.Figure;
import eapli.shodrone.figuremanagement.repositories.FigureRepository;

import java.text.Normalizer;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;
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

    @Override
    public List<Figure> searchFigures(String category, String keyword) {
        return StreamSupport.stream(findAll().spliterator(), false)
                .filter(f -> {
                    String normalizedKeyword = normalize(keyword);
                    return (normalizedKeyword.isBlank() ||
                            normalize(f.categoryName()).contains(normalizedKeyword) ||
                            normalize(f.code().toString()).contains(normalizedKeyword) ||
                            normalize(f.description().toString()).contains(normalizedKeyword) ||
                            normalize(f.version()).contains(normalizedKeyword));
                })
                .collect(Collectors.toList());
    }

    private String normalize(String input) {
        if (input == null) return "";
        String normalized = Normalizer.normalize(input, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .toLowerCase(Locale.ROOT)
                .trim();
        return normalized;
    }
}