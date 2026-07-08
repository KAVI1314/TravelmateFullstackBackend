package com.example.TravelMate.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.TravelMate.entity.Expense;
import com.example.TravelMate.exception.ExpenseNotFoundException;
import com.example.TravelMate.repository.ExpenseRepository;

@Service
public class ExpenseService {

    @Autowired
    private ExpenseRepository expenseRepository;

    public List<Expense> listExpenses() {
        return expenseRepository.findAll();
    }

    public Expense logExpense(Expense expense) {
        return expenseRepository.save(expense);
    }

    public Expense findExpense(Long id) {
        return expenseRepository.findById(id)
                .orElseThrow(() -> new ExpenseNotFoundException("Expense not found"));
    }

    public Expense adjustExpense(Long id, Expense details) {
        Expense existing = expenseRepository.findById(id)
                .orElseThrow(() -> new ExpenseNotFoundException("Expense not found"));

        existing.setCategory(details.getCategory());
        existing.setDescription(details.getDescription());
        existing.setAmount(details.getAmount());
        existing.setCurrency(details.getCurrency());
        existing.setExpenseDate(details.getExpenseDate());
        existing.setPaymentMethod(details.getPaymentMethod());
        existing.setNotes(details.getNotes());

        return expenseRepository.save(existing);
    }

    public void voidExpense(Long id) {
        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() -> new ExpenseNotFoundException("Expense not found"));
        expenseRepository.delete(expense);
    }
}