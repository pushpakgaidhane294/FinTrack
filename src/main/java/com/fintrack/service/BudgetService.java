
package com.fintrack.service;

import com.fintrack.entity.Budget;
import com.fintrack.repository.BudgetRepository;
import org.springframework.stereotype.Service;

import java.time.YearMonth;
import java.util.Optional;

@Service
public class BudgetService {

    private final BudgetRepository budgetRepository;

    public BudgetService(BudgetRepository budgetRepository) {
        this.budgetRepository = budgetRepository;
    }

    public Budget saveBudget(Budget budget) {
        return budgetRepository.save(budget);
    }

    public Optional<Budget> getBudgetByMonth(String month) {
        return budgetRepository.findByMonth(month);
    }

    public String getCurrentMonth() {
        return YearMonth.now().toString();
    }
}
