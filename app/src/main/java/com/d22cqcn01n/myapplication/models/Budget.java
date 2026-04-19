package com.d22cqcn01n.myapplication.models;

public class Budget {
    private int id;
    private int categoryId;
    private double amountLimit;
    private String monthYear; // Định dạng "MM/yyyy" (VD: "03/2026")

    public Budget() {}

    public Budget(int categoryId, double amountLimit, String monthYear) {
        this.categoryId = categoryId;
        this.amountLimit = amountLimit;
        this.monthYear = monthYear;
    }

    // Getters và Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getCategoryId() { return categoryId; }
    public void setCategoryId(int categoryId) { this.categoryId = categoryId; }
    public double getAmountLimit() { return amountLimit; }
    public void setAmountLimit(double amountLimit) { this.amountLimit = amountLimit; }
    public String getMonthYear() { return monthYear; }
    public void setMonthYear(String monthYear) { this.monthYear = monthYear; }
}