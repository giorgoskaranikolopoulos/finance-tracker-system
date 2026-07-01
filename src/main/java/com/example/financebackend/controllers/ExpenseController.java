package com.example.financebackend.controllers;

import com.example.financebackend.models.Expense;
import com.example.financebackend.services.ExpenseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/expenses")  
public class ExpenseController {

    @Autowired
    private ExpenseService expenseService;

    // 1. Εμφάνιση όλων των εξόδων (GET http://localhost:8080/api/expenses)
    @GetMapping
    public List<Expense> getAllExpenses() {
        return expenseService.getAllExpenses();
    }

    // 2. Προσθήκη νέου εξόδου (POST http://localhost:8080/api/expenses)
    @PostMapping
    public Expense createExpense(@RequestBody Expense expense) {
        return expenseService.saveExpense(expense);
    }

    // 3. Διαγραφή εξόδου με βάση το ID (DELETE http://localhost:8080/api/expenses/{id})
    @DeleteMapping("/{id}")
    public void deleteExpense(@PathVariable Long id) {
        expenseService.deleteExpense(id);
    }
}