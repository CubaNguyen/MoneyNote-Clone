package com.d22cqcn01n.myapplication.models;
public class Transaction {
    private int id;
    private double amount;
    private String date; // Lưu dạng chuỗi "dd/MM/yyyy" cho dễ
    private String note;
    private int categoryId;

    public Transaction() {}

    public Transaction(double amount, String date, String note, int categoryId) {
        this.amount = amount;
        this.date = date;
        this.note = note;
        this.categoryId = categoryId;
    }

    // Getters và Setters (Ông tự Generate ra nhé cho đỡ dài dòng)
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }
    public int getCategoryId() { return categoryId; }
    public void setCategoryId(int categoryId) { this.categoryId = categoryId; }
}