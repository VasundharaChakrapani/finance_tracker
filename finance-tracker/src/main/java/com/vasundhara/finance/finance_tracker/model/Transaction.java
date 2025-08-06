package com.vasundhara.finance.finance_tracker.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "transactions")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;


    @NotBlank(message = "Type is required")
    private String type;

    @Enumerated(EnumType.STRING)
     @NotBlank(message = "Category is required")
    private Category category;
 
     @NotNull(message = "Amount is required")
    @Min(value = 1, message = "Amount must be greater than 0")
    private double amount;

    private String description;

    // Constructors
    public Transaction() {}

    public Transaction(String type, Category category, double amount, String description) {
        this.type = type;
        this.category = category;
        this.amount = amount;
        this.description = description;
    }

      @ManyToOne
    @JoinColumn(name = "user_id") // creates a foreign key column in the transactions table
    private User user;

    // Getters & Setters

    public int getId() { return id; }

    public void setId(int id) { this.id = id; }

    public String getType() { return type; }

    public void setType(String type) { this.type = type; }
    public User getUser(){
        return user;
    }

    public void setUser(User user){
        this.user=user;
    }

    public Category getCategory() { return category; }

    public void setCategory(Category category) { this.category = category; }

    public double getAmount() { return amount; }

    public void setAmount(double amount) { this.amount = amount; }

    public String getDescription() { return description; }

    public void setDescription(String description) { this.description = description; }
}
