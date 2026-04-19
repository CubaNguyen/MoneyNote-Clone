package com.d22cqcn01n.myapplication.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "ExpenseManager.db";
    private static final int DATABASE_VERSION = 4; // Tăng version để tự reset bảng

    public static final String TABLE_CATEGORIES = "categories";
    public static final String TABLE_TRANSACTIONS = "transactions";
    public static final String TABLE_BUDGETS = "budgets";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_TABLE_CATEGORIES = "CREATE TABLE " + TABLE_CATEGORIES + "("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "name TEXT,"
                + "type INTEGER,"
                + "icon_name TEXT,"
                + "color_hex TEXT" + ")";
        db.execSQL(CREATE_TABLE_CATEGORIES);

        String CREATE_TABLE_TRANSACTIONS = "CREATE TABLE " + TABLE_TRANSACTIONS + "("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "amount REAL,"
                + "date TEXT,"
                + "note TEXT,"
                + "category_id INTEGER,"
                + "FOREIGN KEY(category_id) REFERENCES " + TABLE_CATEGORIES + "(id)" + ")";
        db.execSQL(CREATE_TABLE_TRANSACTIONS);

        String CREATE_TABLE_BUDGETS = "CREATE TABLE " + TABLE_BUDGETS + "("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "category_id INTEGER,"
                + "amount_limit REAL,"
                + "month_year TEXT,"
                + "FOREIGN KEY(category_id) REFERENCES " + TABLE_CATEGORIES + "(id)" + ")";
        db.execSQL(CREATE_TABLE_BUDGETS);

        insertDefaultCategories(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TRANSACTIONS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_BUDGETS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CATEGORIES);
        onCreate(db);
    }

    private void insertDefaultCategories(SQLiteDatabase db) {
        // 1. Bơm đầy đủ các danh mục CHI (Expense - type = 0) của ông
        Object[][] expenses = {
                {"Food", 0, "ic_food", "#FF9800"},
                {"Houseware", 0, "ic_houseware", "#4CAF50"},
                {"Clothes", 0, "ic_clothes", "#2196F3"},
                {"Cosmetic", 0, "ic_cosmetic", "#E91E63"},
                {"Exchange", 0, "ic_exchange", "#9C27B0"},
                {"Medical", 0, "ic_medical", "#F44336"},
                {"Education", 0, "ic_education", "#795548"},
                {"Electric bill", 0, "ic_electric_bill", "#FFEB3B"},
                {"Transportation", 0, "ic_transportation", "#607D8B"},
                {"Contact fee", 0, "ic_contact_fee", "#00BCD4"},
                {"Housing exp", 0, "ic_housing_exp", "#8D6E63"}
        };
        for (Object[] cat : expenses) {
            ContentValues values = new ContentValues();
            values.put("name", (String) cat[0]);
            values.put("type", (int) cat[1]);
            values.put("icon_name", (String) cat[2]);
            values.put("color_hex", (String) cat[3]);
            db.insert(TABLE_CATEGORIES, null, values);
        }

        // 2. Bơm đầy đủ các danh mục THU (Income - type = 1) của ông
        Object[][] incomes = {
                {"Salary", 1, "ic_salary", "#8BC34A"},
                {"Pocket money", 1, "ic_pocket_money", "#FFC107"},
                {"Bonus", 1, "ic_bonus", "#FF5722"},
                {"Side job", 1, "ic_side_job", "#009688"},
                {"Investment", 1, "ic_investment", "#3F51B5"},
                {"Extra", 1, "ic_extra", "#9E9E9E"}
        };
        for (Object[] cat : incomes) {
            ContentValues values = new ContentValues();
            values.put("name", (String) cat[0]);
            values.put("type", (int) cat[1]);
            values.put("icon_name", (String) cat[2]);
            values.put("color_hex", (String) cat[3]);
            db.insert(TABLE_CATEGORIES, null, values);
        }
    }
}