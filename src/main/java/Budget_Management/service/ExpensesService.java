package Budget_Management.service;

import java.util.UUID;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;


import Budget_Management.dto.ExpensesRequest;
import Budget_Management.entity.Category;
import Budget_Management.entity.Expenses;
import Budget_Management.entity.User;
import Budget_Management.repository.CategoryRepository;
import Budget_Management.repository.ExpensesRepository;
import Budget_Management.repository.UserRepository;

@Service
public class ExpensesService {
    public final ExpensesRepository expensesRepository;
    public final UserRepository userRepository;
    public final CategoryRepository categoryRepository;

    public ExpensesService(ExpensesRepository expensesRepository, UserRepository userRepository, CategoryRepository categoryRepository) {
        this.expensesRepository = expensesRepository;
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
    }

public Expenses createExpense(ExpensesRequest request) {

    User user = userRepository.findById(request.user_id())
        .orElseThrow(() -> new RuntimeException("User not found"));

    Category category = categoryRepository.findById(request.category_id())
        .orElseThrow(() -> new RuntimeException("Category not found"));

    Expenses expenses = new Expenses(
        user,
        category,
        request.amount(),
        request.spent_on(),
        request.note()
    );

    return expensesRepository.save(expenses);
}


public Page<Expenses> getExpensesByUser(
    Long userId,
    int page,
    int size
) {
    Pageable pageable = PageRequest.of(page, size);

    return expensesRepository.findByUser_Id(userId, pageable);
}

public Page<Expenses> getExpensesByCategory(
    UUID categoryId,
    int page,
    int size
) {
    Pageable pageable = PageRequest.of(page, size);

    return expensesRepository.findByCategory_Id(categoryId, pageable);
}

public Page<Expenses> getExpensesByUserAndCategory(
    Long userId,
    UUID categoryId,
    int page,
    int size
) {
    Pageable pageable = PageRequest.of(page, size);

    return expensesRepository.findByUser_IdAndCategory_Id(
        userId,
        categoryId,
        pageable
    );
}

public Expenses getExpenseById(Long id) {
    return expensesRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Expense not found"));
}

public Expenses updateExpense(Long id, ExpensesRequest request) {
    Expenses expenses = expensesRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Expense not found"));

    User user = userRepository.findById(request.user_id())
        .orElseThrow(() -> new RuntimeException("User not found"));

    Category category = categoryRepository.findById(request.category_id())
        .orElseThrow(() -> new RuntimeException("Category not found"));

    expenses.setUser(user);
    expenses.setCategory(category);
    expenses.setAmount(request.amount());
    expenses.setSpentOn(request.spent_on());
    expenses.setNote(request.note());

    return expensesRepository.save(expenses);
}

public void deleteExpense(Long id) {
    Expenses expenses = expensesRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Expense not found"));

    expensesRepository.delete(expenses);
}

}
