package com.vasundhara.finance.finance_tracker.controller;

import com.vasundhara.finance.finance_tracker.model.Transaction;
import com.vasundhara.finance.finance_tracker.model.User;
import com.vasundhara.finance.finance_tracker.repository.TransactionRepository;
import com.vasundhara.finance.finance_tracker.repository.UserRepository;
import com.vasundhara.finance.finance_tracker.model.Category;
import com.vasundhara.finance.finance_tracker.service.TransactionService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private TransactionRepository transactionRepository;

    // 🔵 POST
    @PostMapping
    public ResponseEntity<String> saveTransaction(@RequestBody Transaction transaction) {
         Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
    String username = authentication.getName();

    User user = userRepository.findByUsername(username).orElseThrow();

    transaction.setUser(user);
    transactionRepository.save(transaction);

    return ResponseEntity.ok("Transaction saved");
    }

    // 🔴 DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTransaction(@PathVariable int id) {
        transactionService.deleteTransaction(id);
        return ResponseEntity.noContent().build();
    }

    // 🟢 GET ALL
    @GetMapping
    public ResponseEntity<List<Transaction>> getAllTransactions() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return ResponseEntity.ok(transactionService.getAllTransactions(username));
    }

    // 🟢 GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Transaction> getTransactionById(@PathVariable int id) {
        return transactionService.getTransactionById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 🟣 GET TOTAL BY TYPE
    @GetMapping("/total/type")
    public Double getTotalByType(@RequestParam String type) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return transactionService.getTotalAmountByType(type, username);
    }

    // 🟣 GET TOTAL BY CATEGORY
    @GetMapping("/total/category")
    public Double getTotalByCategory(@RequestParam Category category) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return transactionService.getTotalAmountByCategory(category, username);
    }

    // 🟣 GET TOTAL BY FILTER
    @GetMapping("/total/{filterType}/{value}")
    public ResponseEntity<Double> getTotalByFilter(
            @PathVariable String filterType,
            @PathVariable String value) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Double total;

        switch (filterType.toLowerCase()) {
            case "type":
                total = transactionService.getTotalAmountByType(value, username);
                break;

            case "category":
                try {
                    Category categoryEnum = Category.valueOf(value.toUpperCase());
                    total = transactionService.getTotalAmountByCategory(categoryEnum, username);
                } catch (IllegalArgumentException e) {
                    return ResponseEntity.badRequest().body(null);
                }
                break;

            default:
                return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok(total);
    }
}
