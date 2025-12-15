package com.myfinanceapp.personal_finance_api.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "transactions")
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private BigDecimal amount;
    @Column
    private String description;
    @Column(nullable = false)
    private LocalDate date;
    @ManyToOne(optional = false)
    private Category category;

    public Transaction() {}

    public void setId(Long id){
        this.id = id;
    }

    public void setAmount(BigDecimal amount){
        this.amount = amount;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setCategory(Category category){
        this.category = category;
    }

    public Long getId () {
        return id;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getDescription() {
        return description;
    }

    public LocalDate getDate() {
        return date;
    }

    public Category getCategory() {
        return category;
    }
}
