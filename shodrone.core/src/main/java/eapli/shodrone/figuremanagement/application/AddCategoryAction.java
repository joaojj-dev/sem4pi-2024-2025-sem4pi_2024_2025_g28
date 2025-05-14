package eapli.shodrone.figuremanagement.application;

import eapli.framework.actions.Action;
import eapli.shodrone.figuremanagement.domain.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class AddCategoryAction implements Action {

    private final CategoryService categoryService;

    @Autowired
    public AddCategoryAction(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    public void execute(String name) {
        Category category = categoryService.addCategory(name);
        System.out.println("Category added successfully: " + category);
    }

    @Override
    public boolean execute() {
        return false;
    }
}