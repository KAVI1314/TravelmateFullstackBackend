package com.example.TravelMate.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "expenses")
public class Expense {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "category should not be empty")
    @Size(min = 3, max = 50, message = "category should be between 3 to 50 characters")
    @jakarta.persistence.Column(length = 255)
    private String category;

    @NotBlank(message = "description should not be empty")
    private String description;

    @Min(value = 1, message = "amount should be at least 1")
    private double amount;

    @NotBlank(message = "currency should not be empty")
    private String currency;

    @NotBlank(message = "expenseDate should not be empty")
    private String expenseDate;

    @NotBlank(message = "paymentMethod should not be empty")
    private String paymentMethod; // e.g. Cash, Card, UPI

    @NotBlank(message = "notes should not be empty")
    private String notes;

    public Expense() {
    }

    public Expense(String category, String description, double amount,
            String currency, String expenseDate,
            String paymentMethod, String notes) {
        this.category = category;
        this.description = description;
        this.amount = amount;
        this.currency = currency;
        this.expenseDate = expenseDate;
        this.paymentMethod = paymentMethod;
        this.notes = notes;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getExpenseDate() {
        return expenseDate;
    }

    public void setExpenseDate(String expenseDate) {
        this.expenseDate = expenseDate;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

}
