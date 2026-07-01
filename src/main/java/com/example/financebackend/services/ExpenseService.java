package com.example.financebackend.services;

import com.example.financebackend.models.Expense;
import com.example.financebackend.repositorie.ExpenseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExpenseService {

    @Autowired
    private ExpenseRepository expenseRepository;

  
    public List<Expense> getAllExpenses() {
        return expenseRepository.findAll();
    }

    
    public Expense saveExpense(Expense expense) {
        return expenseRepository.save(expense);
    }

    
    public void deleteExpense(Long id) {
        expenseRepository.deleteById(id);
    }
}