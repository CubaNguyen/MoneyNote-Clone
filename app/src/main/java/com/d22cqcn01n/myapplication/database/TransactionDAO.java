package com.d22cqcn01n.myapplication.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.d22cqcn01n.myapplication.models.ReportItem;
import com.d22cqcn01n.myapplication.models.Transaction;
import java.util.ArrayList;
import java.util.List;

public class TransactionDAO {
    private DatabaseHelper dbHelper;

    public TransactionDAO(Context context) {
        dbHelper = new DatabaseHelper(context);
    }

    public long addTransaction(Transaction transaction) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("amount", transaction.getAmount());
        values.put("date", transaction.getDate());
        values.put("note", transaction.getNote());
        values.put("category_id", transaction.getCategoryId());
        long id = db.insert(DatabaseHelper.TABLE_TRANSACTIONS, null, values);
        db.close();
        return id;
    }

    // MỚI: Hàm sửa giao dịch
    public int updateTransaction(Transaction transaction) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("amount", transaction.getAmount());
        values.put("date", transaction.getDate());
        values.put("note", transaction.getNote());
        values.put("category_id", transaction.getCategoryId());
        int rows = db.update(DatabaseHelper.TABLE_TRANSACTIONS, values, "id = ?", new String[]{String.valueOf(transaction.getId())});
        db.close();
        return rows;
    }

    // MỚI: Hàm xóa giao dịch
    public void deleteTransaction(int id) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        db.delete(DatabaseHelper.TABLE_TRANSACTIONS, "id = ?", new String[]{String.valueOf(id)});
        db.close();
    }

    // MỚI: Lấy danh sách giao dịch theo 1 ngày cụ thể (Dùng cho Calendar)
    public List<Transaction> getTransactionsByDate(String date) {
        List<Transaction> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + DatabaseHelper.TABLE_TRANSACTIONS + " WHERE date = ?", new String[]{date});
        if (cursor.moveToFirst()) {
            do {
                Transaction tx = new Transaction();
                tx.setId(cursor.getInt(0));
                tx.setAmount(cursor.getDouble(1));
                tx.setDate(cursor.getString(2));
                tx.setNote(cursor.getString(3));
                tx.setCategoryId(cursor.getInt(4));
                list.add(tx);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return list;
    }

    // ĐÃ SỬA: Lấy báo cáo theo tháng, hỗ trợ cả Thu (1) và Chi (0)
    public List<ReportItem> getReportByMonth(String monthYear, int type) {
        List<ReportItem> reportList = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        String query = "SELECT c.name, SUM(t.amount) FROM " + DatabaseHelper.TABLE_TRANSACTIONS + " t " +
                "JOIN " + DatabaseHelper.TABLE_CATEGORIES + " c ON t.category_id = c.id " +
                "WHERE t.date LIKE ? AND c.type = ? GROUP BY t.category_id";
        Cursor cursor = db.rawQuery(query, new String[]{"%/" + monthYear, String.valueOf(type)});
        if (cursor.moveToFirst()) {
            do { reportList.add(new ReportItem(cursor.getString(0), cursor.getDouble(1))); } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return reportList;
    }

    // MỚI: Tính tổng Thu/Chi của cả 1 tháng (Dùng cho header trên cùng)
    public double getTotalAmountByMonth(String monthYear, int type) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        double total = 0;
        String query = "SELECT SUM(t.amount) FROM " + DatabaseHelper.TABLE_TRANSACTIONS + " t " +
                "JOIN " + DatabaseHelper.TABLE_CATEGORIES + " c ON t.category_id = c.id " +
                "WHERE t.date LIKE ? AND c.type = ?";
        Cursor cursor = db.rawQuery(query, new String[]{"%/" + monthYear, String.valueOf(type)});
        if (cursor.moveToFirst()) { total = cursor.getDouble(0); }
        cursor.close();
        db.close();
        return total;
    }

    // MỚI: Lấy số tiền ĐÃ TIÊU của một danh mục trong tháng (Dùng cho thanh Budget Left)
    public double getSpentAmountForCategory(int categoryId, String monthYear) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        double total = 0;
        String query = "SELECT SUM(amount) FROM " + DatabaseHelper.TABLE_TRANSACTIONS +
                " WHERE category_id = ? AND date LIKE ?";
        Cursor cursor = db.rawQuery(query, new String[]{String.valueOf(categoryId), "%/" + monthYear});
        if (cursor.moveToFirst()) { total = cursor.getDouble(0); }
        cursor.close();
        db.close();
        return total;
    }
}