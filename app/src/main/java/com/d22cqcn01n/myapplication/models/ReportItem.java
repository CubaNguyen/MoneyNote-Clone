package com.d22cqcn01n.myapplication.models;

public class ReportItem {
    public String categoryName;
    public double totalAmount;

    public ReportItem(String name, double total) {
        this.categoryName = name;
        this.totalAmount = total;
    }
}