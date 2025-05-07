package eapli.shodrone.utentemanagement.domain;

import application.FigureService;
import eapli.shodrone.utentemanagement.domain.Figure;
import org.junit.jupiter.api.Test;
import persistence.FigureRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class FigureServiceTest {

    static class InMemoryFigureRepository implements FigureRepository {
        private final List<Figure> figures = new ArrayList<>();

        @Override
        public List<Figure> findAllActive() {
            List<Figure> activeFigures = new ArrayList<>();
            for (Figure figure : figures) {
                if ("active".equals(figure.getStatus())) {
                    activeFigures.add(figure);
                }
            }
            return activeFigures;
        }

        @Override
        public List<Figure> searchByCategoryOrKeyword(String category, String keyword) {
            List<Figure> results = new ArrayList<>();
            for (Figure figure : figures) {
                if (figure.getCategory().equals(category) || figure.getKeywords().contains(keyword)) {
                    results.add(figure);
                }
            }
            return results;
        }

        @Override
        public void save(Figure figure) {
            figures.add(figure);
        }

        @Override
        public Optional<Figure> findByCode(String code) {
            return figures.stream().filter(f -> f.getCode().equals(code)).findFirst();
        }
    }

    @Test
    void shouldListAllActiveFigures() {
        FigureRepository repository = new InMemoryFigureRepository();
        FigureService service = new FigureService(repository);

        Figure activeFigure = new Figure("Category1", "Description1", List.of("keyword1"), true, "active");
        repository.save(activeFigure);

        List<Figure> activeFigures = service.listActiveFigures();

        assertEquals(1, activeFigures.size());
        assertEquals("active", activeFigures.get(0).getStatus());
    }

    @Test
    void shouldSearchFiguresByCategoryOrKeyword() {
        FigureRepository repository = new InMemoryFigureRepository();
        FigureService service = new FigureService(repository);

        Figure figure = new Figure("Category2", "Description2", List.of("keyword2"), true, "active");
        repository.save(figure);

        List<Figure> searchResults = service.searchFigures("Category2", "keyword2");

        assertEquals(1, searchResults.size());
        assertEquals("Category2", searchResults.get(0).getCategory());
    }

    @Test
    void shouldAddNewFigureToRepository() {
        FigureRepository repository = new InMemoryFigureRepository();
        FigureService service = new FigureService(repository);

        Figure newFigure = new Figure("Category3", "Description3", List.of("keyword3"), true, "active");

        service.addFigure(newFigure);

        List<Figure> allFigures = repository.findAllActive();
        assertEquals(1, allFigures.size());
    }
}