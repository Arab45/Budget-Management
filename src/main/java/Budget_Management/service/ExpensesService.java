package Budget_Management.service;

import Budget_Management.dto.ExpensesRequest;
import Budget_Management.entity.Category;
import Budget_Management.entity.Expenses;
import Budget_Management.entity.User;
import Budget_Management.repository.CategoryRepository;
import Budget_Management.repository.ExpensesRepository;
import Budget_Management.repository.UserRepository;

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

    // public ExpensesRepository getExpensesRepository() {
    //      var expensesData = expensesRepository.findAll();
    //     //  return expensesData;
    // }
    
}
