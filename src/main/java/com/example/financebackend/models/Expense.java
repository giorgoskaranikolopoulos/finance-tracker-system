package com.example.financebackend.models;

import java.time.LocalDate;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity
@Table(name = "expenses")
public class Expense {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long id;
    
    private Double amount;
    private String category;
    private LocalDate date;
    private String comment;
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false) // Συνδέει το έξοδο με το ID του χρήστη
    private User user;

    
    public Expense() {
    }

    
 
    public Expense(Double amount, String category, LocalDate date, String comment, User user) {
        this.amount = amount;
        this.category = category;
        this.date = date;
        this.comment = comment;
        this.user = user; 
    }

    
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }
    
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
}