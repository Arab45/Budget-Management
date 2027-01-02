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

import Budget_Management.dto.IncomeRequest;
import Budget_Management.entity.Income;
import Budget_Management.service.IncomeService;

@RestController
@RequestMapping("/api/income")
public class IncomeController {
    public final IncomeService incomeService;

    public IncomeController(IncomeService incomeService){
        this.incomeService = incomeService;
    }


    @PostMapping
    public Income createIncome(@RequestBody IncomeRequest request) {
        return incomeService.createIncome(request);
    }

    @GetMapping("/user/{userId}")
    public Page<Income> getIncomeByUser(@PathVariable Long userId, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        return incomeService.getIncomeByUser(userId, page, size);
    }

    @PutMapping("/{incomeId}")
    public Income updateIncome(@PathVariable Long incomeId, @RequestBody IncomeRequest request) {
        return incomeService.updateIncome(incomeId, request);
    }

    @DeleteMapping("/{incomeId}")
    public void deleteIncome(@PathVariable Long incomeId) {
        incomeService.deleteIncome(incomeId);
    }

}
