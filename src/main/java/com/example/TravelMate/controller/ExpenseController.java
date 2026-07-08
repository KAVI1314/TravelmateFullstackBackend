package com.example.TravelMate.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import jakarta.validation.Valid;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import com.example.TravelMate.entity.Expense;
import com.example.TravelMate.service.ExpenseService;

@RestController
@RequestMapping("/expenses")
public class ExpenseController {

    @Autowired
    private ExpenseService expenseService;

    @GetMapping
    public List<Expense> listExpenses() {
        return expenseService.listExpenses();
    }

    @GetMapping("/{id}")
    public Expense findExpense(@PathVariable Long id) {
        return expenseService.findExpense(id);
    }

    @PostMapping
    public Expense logExpense(@Valid @RequestBody Expense expense) {
        return expenseService.logExpense(expense);
    }

    @PutMapping("/{id}")
    public Expense adjustExpense(@PathVariable Long id,
            @Valid @RequestBody Expense expense) {
        return expenseService.adjustExpense(id, expense);
    }

    @DeleteMapping("/{id}")
    public String voidExpense(@PathVariable Long id) {
        expenseService.voidExpense(id);
        return "Expense deleted successfully";
    }

    @GetMapping("/crsf")
    public CsrfToken crsf(CsrfToken token) {
        return token;
    }
}
