package Budget_Management.service;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import Budget_Management.dto.BudgetRequest;
import Budget_Management.dto.BudgetResponse;
import Budget_Management.entity.Budgets;
import Budget_Management.entity.Category;
import Budget_Management.repository.BudgetRepository;
import Budget_Management.repository.CategoryRepository;
import jakarta.transaction.TransactionScoped;
import jakarta.transaction.Transactional;

@Service
public class BudgetService {

    private final BudgetRepository budgetRepository;
    private final CategoryRepository categoryRepository;

    public BudgetService(BudgetRepository budgetRepository, CategoryRepository categoryRepository) {
        this.budgetRepository = budgetRepository;
        this.categoryRepository = categoryRepository;
    }

    // get all budgets
    public List<BudgetResponse> getAllBudgets(Long userId) {

        return budgetRepository.findAllByUser_Id(userId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // create budgets
    @Transactional
    public BudgetResponse createBudget(Long userId, BudgetRequest request) {
       
        Category category = categoryRepository
                .findByIdAndUser_Id(request.getCategoryId(), userId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Category not found"));
    


     if (request.getMonth() == null ||
                request.getLimitAmount() == null ||
                request.getLimitAmount().signum() <= 0) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "A valid month and positive budget amount are required");
        }
    

      if (budgetRepository.existsByCategory_IdAndMonth(
                category.getId(), request.getMonth())) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "A budget already exists for this category and month");
        }

          Budgets budget = new Budgets();

        budget.setUser(category.getUser());
        budget.setCategory(category);
        budget.setlimitAmount(request.getLimitAmount());
        budget.setMonth(request.getMonth());
        budget.setRollover(
                Boolean.TRUE.equals(request.getRollover()));

        Budgets savedBudget = budgetRepository.save(budget);

        return mapToResponse(savedBudget);
    }
    // UPDATE BUDGET
    @Transactional
    public BudgetResponse updateBudget(
            UUID budgetId, Long userId, BudgetRequest request) {

        Budgets budget = budgetRepository
                .findByIdAndUser_Id(budgetId, userId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Budget not found"));

        Category category = budget.getCategory();

        if (request.getCategoryId() != null) {

            category = categoryRepository
                    .findByIdAndUser_Id(request.getCategoryId(), userId)
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND, "Category not found"));
        }

        var newMonth = request.getMonth() != null
                ? request.getMonth()
                : budget.getMonth();

        if (budgetRepository.existsByCategory_IdAndMonthAndIdNot(
                category.getId(), newMonth, budgetId)) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Another budget already exists for this category and month");
        }

        if (request.getLimitAmount() != null) {

            if (request.getLimitAmount().signum() <= 0) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Budget amount must be greater than zero");
            }

            budget.setlimitAmount(request.getLimitAmount());
        }

        budget.setCategory(category);
        budget.setMonth(newMonth);

        if (request.getRollover() != null) {
            budget.setRollover(request.getRollover());
        }

        return mapToResponse(budgetRepository.save(budget));
    }

    // DELETE BUDGET
    @Transactional
    public void deleteBudget(UUID budgetId, Long userId) {

        Budgets budget = budgetRepository
                .findByIdAndUser_Id(budgetId, userId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Budget not found"));

        budgetRepository.delete(budget);
    }

    // ENTITY TO RESPONSE DTO
    private BudgetResponse mapToResponse(Budgets budget) {

        BudgetResponse response = new BudgetResponse();

        response.setId(budget.getId());
        response.setCategoryId(budget.getCategory().getId());
        response.setLimitAmount(budget.getlimitAmount());
        response.setMonth(budget.getMonth());
        response.setRollover(budget.getRollover());
        response.setCreatedAt(budget.getCreatedAt());

        return response;
    }

}
