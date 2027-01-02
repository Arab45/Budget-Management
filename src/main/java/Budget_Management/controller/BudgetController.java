package Budget_Management.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import Budget_Management.dto.BudgetRequest;
import Budget_Management.dto.BudgetResponse;
import Budget_Management.service.BudgetService;
import jakarta.validation.Valid;


@RestController
@RequestMapping("/budgets")
public class BudgetController {
     private final BudgetService budgetService;

    public BudgetController(BudgetService budgetService) {
        this.budgetService = budgetService;
    }

    // GET ALL BUDGETS
    @GetMapping
    public ResponseEntity<List<BudgetResponse>> getAllBudgets(
            @RequestParam Long userId) {

        return ResponseEntity.ok(
                budgetService.getAllBudgets(userId)
        );
    }

    // CREATE BUDGET
    @PostMapping
    public ResponseEntity<BudgetResponse> createBudget(
            @RequestParam Long userId,
            @Valid @RequestBody BudgetRequest request) {

        BudgetResponse response =
                budgetService.createBudget(userId, request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // UPDATE BUDGET
    @PatchMapping("/{id}")
    public ResponseEntity<BudgetResponse> updateBudget(
            @PathVariable UUID id,
            @RequestParam Long userId,
            @RequestBody BudgetRequest request) {

        return ResponseEntity.ok(
                budgetService.updateBudget(id, userId, request)
        );
    }

    // DELETE BUDGET
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBudget(
            @PathVariable UUID id,
            @RequestParam Long userId) {

        budgetService.deleteBudget(id, userId);

        return ResponseEntity.noContent().build();
    }
}
