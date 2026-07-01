package com.example.financebackend;

import com.example.financebackend.models.Expense;
import com.example.financebackend.models.User;
import com.example.financebackend.repositorie.ExpenseRepository;
import com.example.financebackend.repositorie.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;
import java.util.List;

@SpringBootApplication
public class FinanceBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(FinanceBackendApplication.class, args);
    }

    @Bean
    public CommandLineRunner demo(UserRepository userRepo, ExpenseRepository expenseRepo) {
        return (args) -> {
            // ΣΩΣΤΗ ΣΕΙΡΑ: Σβήνουμε ΠΡΩΤΑ τα έξοδα που εξαρτώνται από τους χρήστες
            expenseRepo.deleteAll();
            // Μετά σβήνουμε τους χρήστες
            userRepo.deleteAll();

            // 1. Δημιουργία και αποθήκευση του Χρήστη
            User user1 = new User("giannis_99", "giannis@email.com");
            userRepo.save(user1);

            // 2. Δημιουργία εξόδων και σύνδεση με τον user1
            Expense e1 = new Expense(50.0, "Supermarket", LocalDate.now(), "Ψώνια", user1);
            expenseRepo.save(e1);

            Expense e2 = new Expense(12.5, "Entertainment", LocalDate.now(), "Σινεμά", user1);
            expenseRepo.save(e2);

            Expense e3 = new Expense(5.0, "Coffee", LocalDate.now(), "Καφές", user1);
            expenseRepo.save(e3);

            System.out.println(">> ΔΕΔΟΜΕΝΑ ΕΓΓΡΑΦΗΚΑΝ ΕΠΙΤΥΧΩΣ! <<");

            // Υπολογισμός
            List<Expense> allExpenses = expenseRepo.findAll();
            double total = 0;
            for (Expense e : allExpenses) {
                total += e.getAmount();
            }
            
            System.out.println("-------------------------------------------------");
            System.out.println("📊 ΟΙΚΟΝΟΜΙΚΗ ΑΝΑΦΟΡΑ ΓΙΑ ΤΟΝ ΧΡΗΣΤΗ: " + user1.getUsername());
            System.out.println("💰 Συνολικά Έξοδα: " + total + " €");
            System.out.println("-------------------------------------------------");
        };
    }
    }
