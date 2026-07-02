package com.example.financebackend.controllers;

import com.example.financebackend.dto.ExpenseDTO;
import com.example.financebackend.models.Expense;
import com.example.financebackend.services.ExpenseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/expenses")  
public class ExpenseController {

    @Autowired
    private ExpenseService expenseService;

    // 1. Εμφάνιση όλων των εξόδων (Επιστρέφει List από ExpenseDTO)
    @GetMapping
    public List<ExpenseDTO> getAllExpenses() {
        List<Expense> expenses = expenseService.getAllExpenses();
        
        // Μετατρέπουμε κάθε Expense της λίστας σε ExpenseDTO
        return expenses.stream()
                       .map(ExpenseDTO::fromEntity)
                       .collect(Collectors.toList());
    }

    // 2. Προσθήκη νέου εξόδου (Δέχεται και επιστρέφει ExpenseDTO)
    @PostMapping
    public ExpenseDTO createExpense(@RequestBody Expense expense) {
        // Αποθηκεύουμε το έξοδο στη βάση μέσω του service
        Expense savedExpense = expenseService.saveExpense(expense);
        
        // Μετατρέπουμε το αποθηκευμένο Entity σε DTO πριν το επιστρέψουμε
        return ExpenseDTO.fromEntity(savedExpense);
    }

    // 3. Διαγραφή εξόδου με βάση το ID (Παραμένει ίδιο)
    @DeleteMapping("/{id}")
    public void deleteExpense(@PathVariable Long id) {
        expenseService.deleteExpense(id);
    }
}