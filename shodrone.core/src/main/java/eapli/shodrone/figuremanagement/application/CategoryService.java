package eapli.shodrone.figuremanagement.application;

import eapli.shodrone.figuremanagement.domain.Category;
import eapli.shodrone.figuremanagement.repositories.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {
    private final CategoryRepository repository;

    public CategoryService(CategoryRepository repository) {
        this.repository = repository;
    }

    public Category addCategory(String name) {
        if (repository.existsByName(name)) {
            throw new IllegalArgumentException("Category with the same name already exists");
        }
        Category category = new Category(name);
        return repository.save(category);
    }

    public List<Category> getAllCategories() {
        return repository.findAll();
    }
}