package Budget_Management.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import Budget_Management.service.CategoryService;

@RestController
@RequestMapping("/categories")
public class CategoriesController {
    private final CategoryService CategoryService;

    public CategoriesController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }
}
