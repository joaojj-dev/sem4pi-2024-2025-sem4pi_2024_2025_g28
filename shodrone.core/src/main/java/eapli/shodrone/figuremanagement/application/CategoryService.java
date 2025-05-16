package eapli.shodrone.figuremanagement.application;

import eapli.framework.general.domain.model.Designation;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.shodrone.figuremanagement.domain.Category;
import eapli.shodrone.figuremanagement.repositories.CategoryRepository;
import org.springframework.stereotype.Service;
import persistence.PersistenceContext;
import usermanagement.domain.ShodroneRoles;

@Service
public class CategoryService {
    private final AuthorizationService authz;
    private final CategoryRepository categoryRepository;

    public CategoryService() {
        this.authz = AuthzRegistry.authorizationService();
        this.categoryRepository = PersistenceContext.repositories().categories();
    }

    public Category addCategory(final String name) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_MANAGER, ShodroneRoles.CRM_COLLABORATOR);
        return categoryRepository.save(new Category(name));
    }

    public Category editCategory(final String currentName, final String newName) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_MANAGER, ShodroneRoles.CRM_COLLABORATOR);

        Category existing = categoryRepository.ofIdentity(currentName)
                .orElseThrow(() -> new IllegalArgumentException("Category not found: " + currentName));

        if (!currentName.equals(newName) && categoryRepository.existsByName(newName)) {
            throw new IllegalArgumentException("A category with the new name already exists.");
        }

        // Delete old and create new (new creation date is assigned)
        categoryRepository.delete(existing);
        return categoryRepository.save(new Category(newName));
    }
    public Category findByName(final String name) {
        return categoryRepository.ofIdentity(name).orElse(null); // ou findById(name)
    }

    public Category updateStatus(final String name, final boolean newStatus) {
        final Category category = categoryRepository.ofIdentity(name).orElseThrow(() ->
                new IllegalArgumentException("Category not found: " + name));

        category.setStatus(newStatus);
        return categoryRepository.save(category);
    }
    public Iterable<Category> getInactiveCategories() {
        return categoryRepository.findInactiveCategories();
    }

    public void deleteCategory(final String name) {
        Category category = categoryRepository.ofIdentity(name).orElseThrow(() ->
                new IllegalArgumentException("Category not found: " + name));
        categoryRepository.delete(category);
    }

    public Iterable<Category> getActiveCategories() {
        return categoryRepository.findActiveCategories();
    }

    public Iterable<Category> getAllCategories() {
        return categoryRepository.findAll();
    }
}