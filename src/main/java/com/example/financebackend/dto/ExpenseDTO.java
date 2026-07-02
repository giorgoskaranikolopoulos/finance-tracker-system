package com.example.financebackend.dto;

import java.time.LocalDate;

public class ExpenseDTO {
    private Long id;
    private Double amount;
    private String comment;
    private LocalDate date;
    private UserDTO user; // Εδώ χρησιμοποιούμε το DTO!

    // Κατασκευαστές
    public ExpenseDTO() {}

    public ExpenseDTO(Long id, Double amount, String comment, LocalDate date, UserDTO user) {
        this.id = id;
        this.amount = amount;
        this.comment = comment;
        this.date = date;
        this.user = user;
    }

    // Getters και Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }

    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public UserDTO getUser() { return user; }
    public void setUser(UserDTO user) { this.user = user; }
    
 // Μέθοδος που μετατρέπει το Entity της βάσης σε DTO
    public static ExpenseDTO fromEntity(com.example.financebackend.models.Expense expense) {
        if (expense == null) return null;
        
        // 1. Μετατρέπουμε τον User του εξόδου σε UserDTO
        UserDTO userDTO = null;
        if (expense.getUser() != null) {
            userDTO = new UserDTO(
                expense.getUser().getId(),
                expense.getUser().getUsername(),
                expense.getUser().getEmail()
            );
        }
        
        // 2. Επιστρέφουμε το νέο ExpenseDTO
        return new ExpenseDTO(
            expense.getId(),
            expense.getAmount(),
            expense.getComment(),
            expense.getDate(),
            userDTO
        );
    }
}