package Budget_Management.controller;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import Budget_Management.dto.ExpensesRequest;
import Budget_Management.entity.Expenses;
import Budget_Management.service.ExpensesService;

@RestController
@RequestMapping("/api/expenses")
public class ExpensesController {
    public final ExpensesService expensesService;

    public ExpensesController(ExpensesService expensesService) {
        this.expensesService = expensesService;
    }

    @PostMapping
    public Expenses createExpenses(@RequestBody ExpensesRequest request) {
        return expensesService.createExpense(request);
    }

    @GetMapping("/user/{userId}")
    public Page<Expenses> getExpensesByUser(@PathVariable Long userId, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        return expensesService.getExpensesByUser(userId, page, size);
    }

    @GetMapping("/category/{categoryId}")
    public Page<Expenses> getExpensesByCategory(@PathVariable java.util.UUID categoryId, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        return expensesService.getExpensesByCategory(categoryId, page, size);
    }

    @GetMapping("/user/{userId}/category/{categoryId}")
    public Page<Expenses> getExpensesByUserAndCategory(@PathVariable Long userId, @PathVariable java.util.UUID categoryId, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        return expensesService.getExpensesByUserAndCategory(userId, categoryId, page, size);
    }

    @PutMapping("/{expenseId}")
    public Expenses updateExpenses(@PathVariable Long expenseId, @RequestBody ExpensesRequest request) {
        return expensesService.updateExpense(expenseId, request);
    }

    @DeleteMapping("/{expenseId}")
    public void deleteExpenses(@PathVariable Long expenseId) {
        expensesService.deleteExpense(expenseId);
    }
}
