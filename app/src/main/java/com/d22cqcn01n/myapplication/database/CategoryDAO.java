package com.d22cqcn01n.myapplication.database;


import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.d22cqcn01n.myapplication.models.Category;

import java.util.ArrayList;
import java.util.List;

public class CategoryDAO {
    private DatabaseHelper dbHelper;

    public CategoryDAO(Context context) {
        dbHelper = new DatabaseHelper(context);
    }

    public List<Category> getAllCategories() {
        List<Category> list = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + DatabaseHelper.TABLE_CATEGORIES;

        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                Category cat = new Category();
                cat.setId(cursor.getInt(0));
                cat.setName(cursor.getString(1));
                cat.setType(cursor.getInt(2));
                cat.setIconName(cursor.getString(3)); // Lấy icon
                cat.setColorHex(cursor.getString(4)); // Lấy màu
                list.add(cat);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return list;
    }

    public long addCategory(Category category) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", category.getName());
        values.put("type", category.getType());
        values.put("icon_name", category.getIconName());
        values.put("color_hex", category.getColorHex());
        long id = db.insert(DatabaseHelper.TABLE_CATEGORIES, null, values);
        db.close();
        return id;
    }

    // MỚI: Hàm Update danh mục
    public int updateCategory(Category category) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", category.getName());
        values.put("type", category.getType());
        values.put("icon_name", category.getIconName());
        values.put("color_hex", category.getColorHex());
        int rows = db.update(DatabaseHelper.TABLE_CATEGORIES, values, "id = ?", new String[]{String.valueOf(category.getId())});
        db.close();
        return rows;
    }

    public void deleteCategory(int id) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        db.delete(DatabaseHelper.TABLE_CATEGORIES, "id = ?", new String[]{String.valueOf(id)});
        db.close();
    }
}