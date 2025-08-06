package com.vasundhara.finance.finance_tracker.service;

import com.vasundhara.finance.finance_tracker.model.Transaction;
import com.vasundhara.finance.finance_tracker.model.User;
import com.vasundhara.finance.finance_tracker.model.Category;
import com.vasundhara.finance.finance_tracker.repository.TransactionRepository;
import com.vasundhara.finance.finance_tracker.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private UserRepository userRepository;

    public Transaction saveTransaction(Transaction transaction, String username) {
        User user = userRepository.findByUsername(username)
                        .orElseThrow(() -> new RuntimeException("User not found"));
        transaction.setUser(user);
        return transactionRepository.save(transaction);
    }

    public void deleteTransaction(int id) {
        transactionRepository.deleteById(id);
    }

    public List<Transaction> getAllTransactions(String username) {
        return transactionRepository.findByUserUsername(username);
    }

    public Optional<Transaction> getTransactionById(int id) {
        return transactionRepository.findById(id);
    }

    public Double getTotalAmountByType(String type, String username) {
        return transactionRepository.getTotalAmountByType(type, username);
    }

    public Double getTotalAmountByCategory(Category category, String username) {
        return transactionRepository.getTotalAmountByCategory(category, username);
    }
}
