package Budget_Management.service;

import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

import Budget_Management.dto.CategoryRequest;
import Budget_Management.dto.CategoryResponse;
import Budget_Management.entity.Category;
import Budget_Management.repository.CategoryRepository;
import jakarta.transaction.Transactional;

@Service
public class CategoryService {
    private final CategoryRepository categoryRepository;

    // constructor
    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<CategoryResponse> getAllCategories() {
        return categoryRepository.findAll().stream().map(this::mapToResponse).toList();
    }

    // create category
    public CategoryResponse createCategory(CategoryRequest req) {
        Category category = new Category();
        category.setName(req.getName());
        category.setType(req.getType());

        Category savedCategory = categoryRepository.save(category);

        return mapToResponse(savedCategory);
    }

    // patch category
    public CategoryResponse updateCategory(UUID id, CategoryRequest req) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        if (req.getName() != null) {
            category.setName(req.getName());
        }

        if (req.getType() != null) {
            category.setType(req.getType());
        }

        Category updatedCategory = categoryRepository.save(category);

        return mapToResponse(updatedCategory);
    }

    // DELETE
    @Transactional
    public void deleteCategory(UUID id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("The selected category is not found"));

        categoryRepository.delete(category);
    }

    // return entityas response DTO
    private CategoryResponse mapToResponse(Category category) {
        CategoryResponse res = new CategoryResponse();

        res.setId(category.getId());
        res.setName(category.getName());
        res.setType(category.getType());

        return res;
    }

}
