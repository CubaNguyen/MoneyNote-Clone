package com.d22cqcn01n.myapplication.database;

import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.d22cqcn01n.myapplication.models.Budget;

public class BudgetDAO {
    private DatabaseHelper dbHelper;
    private Context context;

    public BudgetDAO(Context context) {
        this.context = context;
        dbHelper = new DatabaseHelper(context);
    }

    public long setBudget(Budget budget) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("category_id", budget.getCategoryId());
        values.put("amount_limit", budget.getAmountLimit());
        values.put("month_year", budget.getMonthYear());
        long id = db.replace(DatabaseHelper.TABLE_BUDGETS, null, values);
        db.close();
        return id;
    }

    public double getLimit(int categoryId, String monthYear) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        double limit = 0;
        Cursor cursor = db.rawQuery("SELECT amount_limit FROM " + DatabaseHelper.TABLE_BUDGETS +
                " WHERE category_id = ? AND month_year = ?", new String[]{String.valueOf(categoryId), monthYear});
        if (cursor.moveToFirst()) { limit = cursor.getDouble(0); }
        cursor.close();
        db.close();
        return limit;
    }

    // MỚI: Thiết lập Tổng ngân sách (Total Budget) của tháng dùng SharedPreferences cho gọn nhẹ
    public void setTotalBudgetLimit(double limit, String monthYear) {
        SharedPreferences prefs = context.getSharedPreferences("TotalBudgets", Context.MODE_PRIVATE);
        prefs.edit().putFloat("total_" + monthYear, (float) limit).apply();
    }

    // MỚI: Lấy Tổng ngân sách của tháng
    public double getTotalBudgetLimit(String monthYear) {
        SharedPreferences prefs = context.getSharedPreferences("TotalBudgets", Context.MODE_PRIVATE);
        return prefs.getFloat("total_" + monthYear, 0f);
    }
}