
package com.fintrack.controller;

import com.fintrack.entity.Transaction;
import com.fintrack.entity.Budget;
import com.fintrack.service.TransactionService;
import com.fintrack.service.BudgetService;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.time.YearMonth;

@Controller
public class TransactionController {

    private final TransactionService transactionService;
    private final BudgetService budgetService;

    public TransactionController(
            TransactionService transactionService,
            BudgetService budgetService) {

        this.transactionService = transactionService;
        this.budgetService = budgetService;
    }

    // Dashboard
    @GetMapping("/")
    public String dashboard(Model model) {

        model.addAttribute("transactions",
                transactionService.getAllTransactions());

        model.addAttribute("totalIncome",
                transactionService.getTotalIncome());

        model.addAttribute("totalExpenses",
                transactionService.getTotalExpenses());

        model.addAttribute("balance",
                transactionService.getBalance());

        // Current month budget
        String currentMonth = YearMonth.now().toString();

        Budget budget = budgetService
                .getBudgetByMonth(currentMonth)
                .orElse(null);

        BigDecimal monthlyBudget = budget != null
                ? budget.getLimitAmount()
                : BigDecimal.ZERO;

        // Calculate current month expenses
        BigDecimal monthlyExpenses = transactionService
                .getAllTransactions()
                .stream()
                .filter(t -> "EXPENSE".equalsIgnoreCase(t.getType()))
                .filter(t -> t.getTransactionDate() != null)
                .filter(t -> YearMonth.from(t.getTransactionDate())
                        .toString().equals(currentMonth))
                .map(Transaction::getAmount)
                .filter(amount -> amount != null)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // Remaining budget
        BigDecimal remainingBudget =
                monthlyBudget.subtract(monthlyExpenses);

        // Budget usage percentage
        double budgetPercentage = 0;

        if (monthlyBudget.compareTo(BigDecimal.ZERO) > 0) {

            budgetPercentage = monthlyExpenses
                    .multiply(BigDecimal.valueOf(100))
                    .divide(
                            monthlyBudget,
                            2,
                            java.math.RoundingMode.HALF_UP
                    )
                    .doubleValue();
        }

        model.addAttribute("monthlyBudget", monthlyBudget);
        model.addAttribute("monthlyExpenses", monthlyExpenses);
        model.addAttribute("remainingBudget", remainingBudget);
        model.addAttribute("budgetPercentage", budgetPercentage);
        model.addAttribute("hasBudget", budget != null);

        return "dashboard";
    }

    // Show Add Transaction Page
    @GetMapping("/transactions/add")
    public String showAddForm(Model model) {

        model.addAttribute("transaction", new Transaction());

        return "add-transaction";
    }

    // Save Transaction
    @PostMapping("/transactions/save")
    public String saveTransaction(
            @ModelAttribute Transaction transaction) {

        transactionService.saveTransaction(transaction);

        return "redirect:/";
    }

    // Show Edit Transaction Page
    @GetMapping("/transactions/edit/{id}")
    public String showEditForm(
            @PathVariable Long id,
            Model model) {

        model.addAttribute(
                "transaction",
                transactionService.getTransactionById(id)
        );

        return "add-transaction";
    }

    // Update Transaction
    @PostMapping("/transactions/update/{id}")
    public String updateTransaction(
            @PathVariable Long id,
            @ModelAttribute Transaction transaction) {

        transactionService.updateTransaction(id, transaction);

        return "redirect:/";
    }

    // Delete Transaction
    @PostMapping("/transactions/delete/{id}")
    public String deleteTransaction(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        transactionService.deleteTransaction(id);

        redirectAttributes.addFlashAttribute(
                "successMessage",
                "Transaction deleted successfully!"
        );

        return "redirect:/";
    }

    // Export Transactions to CSV
    @GetMapping("/transactions/export")
    public void exportTransactions(
            HttpServletResponse response) throws IOException {

        response.setContentType("text/csv");
        response.setCharacterEncoding("UTF-8");

        response.setHeader(
                "Content-Disposition",
                "attachment; filename=fintrack_transactions.csv"
        );

        PrintWriter writer = response.getWriter();

        // UTF-8 BOM for Excel compatibility
        writer.write("\uFEFF");

        // CSV Column Headers
        writer.println(
                "ID,Title,Category,Type,Amount,Date,Description"
        );

        // Export all transactions
        for (Transaction t : transactionService.getAllTransactions()) {

            writer.println(
                    csvValue(String.valueOf(t.getId())) + "," +
                            csvValue(t.getTitle()) + "," +
                            csvValue(t.getCategory()) + "," +
                            csvValue(t.getType()) + "," +
                            csvValue(t.getAmount() == null
                                    ? ""
                                    : t.getAmount().toString()) + "," +
                            csvValue(t.getTransactionDate() == null
                                    ? ""
                                    : t.getTransactionDate().toString()) + "," +
                            csvValue(t.getDescription())
            );
        }

        writer.flush();
    }

    // Safely format CSV values
    private String csvValue(String value) {

        if (value == null) {
            value = "";
        }

        return "\"" + value.replace("\"", "\"\"") + "\"";
    }
}
