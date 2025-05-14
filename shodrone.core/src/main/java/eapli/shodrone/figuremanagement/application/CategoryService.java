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

    public Category addCategory(final String name, final boolean status) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_MANAGER, ShodroneRoles.CRM_COLLABORATOR);

        return categoryRepository.save(new Category(Designation.valueOf(name), status));
    }

    public Iterable<Category> getAllCategories() {
        return categoryRepository.findAll();
    }
}