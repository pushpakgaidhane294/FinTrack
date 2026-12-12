
package com.fintrack.controller;

import com.fintrack.entity.Budget;
import com.fintrack.service.BudgetService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class BudgetController {

    private final BudgetService budgetService;

    public BudgetController(BudgetService budgetService) {
        this.budgetService = budgetService;
    }

    @GetMapping("/budget")
    public String showBudget(Model model) {

        String currentMonth = budgetService.getCurrentMonth();

        Budget budget = budgetService
                .getBudgetByMonth(currentMonth)
                .orElse(new Budget());

        model.addAttribute("budget", budget);
        model.addAttribute("currentMonth", currentMonth);

        return "budget";
    }

    @PostMapping("/budget/save")
    public String saveBudget(@RequestParam String month,
                             @RequestParam java.math.BigDecimal limitAmount) {

        Budget budget = budgetService
                .getBudgetByMonth(month)
                .orElse(new Budget());

        budget.setMonth(month);
        budget.setLimitAmount(limitAmount);

        budgetService.saveBudget(budget);

        return "redirect:/budget";
    }
}
