
package com.fintrack.controller;

import com.fintrack.entity.Transaction;
import com.fintrack.service.TransactionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
public class AnalyticsController {

    private final TransactionService transactionService;

    public AnalyticsController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping("/analytics")
    public String analytics(Model model) {

        var transactions = transactionService.getAllTransactions();

        BigDecimal income = transactionService.getTotalIncome();
        BigDecimal expenses = transactionService.getTotalExpenses();

        // Category-wise expenses
        Map<String, BigDecimal> categoryExpenses =
                transactions.stream()
                        .filter(t -> "EXPENSE".equalsIgnoreCase(t.getType()))
                        .collect(Collectors.groupingBy(
                                Transaction::getCategory,
                                Collectors.reducing(
                                        BigDecimal.ZERO,
                                        Transaction::getAmount,
                                        BigDecimal::add
                                )
                        ));

        // Monthly expenses for the last six months
        Map<String, BigDecimal> monthlyExpenses = new LinkedHashMap<>();

        for (int i = 5; i >= 0; i--) {

            YearMonth month = YearMonth.now().minusMonths(i);

            BigDecimal total = transactions.stream()
                    .filter(t -> "EXPENSE".equalsIgnoreCase(t.getType()))
                    .filter(t -> YearMonth.from(t.getTransactionDate()).equals(month))
                    .map(Transaction::getAmount)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            monthlyExpenses.put(month.toString(), total);
        }

        model.addAttribute("totalIncome", income);
        model.addAttribute("totalExpenses", expenses);
        model.addAttribute("balance", income.subtract(expenses));
        model.addAttribute("categoryExpenses", categoryExpenses);
        model.addAttribute("monthlyExpenses", monthlyExpenses);

        return "analytics";
    }
}
