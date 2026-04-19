package com.d22cqcn01n.myapplication;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.d22cqcn01n.myapplication.database.DatabaseHelper;
import com.d22cqcn01n.myapplication.database.TransactionDAO;
import com.d22cqcn01n.myapplication.models.Transaction;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // --- KHỞI TẠO HỆ THỐNG (CHỈ CHẠY 1 LẦN DUY NHẤT) ---
        checkFirstRun();
    }

    private void checkFirstRun() {
        SharedPreferences prefs = getSharedPreferences("app_prefs", MODE_PRIVATE);
        boolean isFirstRun = prefs.getBoolean("isFirstRun", true);

        if (isFirstRun) {
            Log.d("BACKEND_INFO", "Lần đầu chạy app: Khởi tạo hệ thống Database...");

            // 1. Chỉ cần gọi DatabaseHelper 1 lần, nó sẽ tự chạy onCreate để tạo bảng và Categories
            DatabaseHelper dbHelper = new DatabaseHelper(this);
            dbHelper.getWritableDatabase(); // Lệnh này kích hoạt việc tạo file DB

            // 2. (Tùy chọn) Bơm 1 giao dịch mẫu để team UI thấy data khi họ code
            TransactionDAO dao = new TransactionDAO(this);
            dao.addTransaction(new Transaction(0, "2026-03-31", "Chào mừng bạn sử dụng app", 1));

            // 3. Đánh dấu đã xong, lần sau không vào đây nữa
            prefs.edit().putBoolean("isFirstRun", false).apply();
            Log.d("BACKEND_INFO", "Khởi tạo hoàn tất!");
        } else {
            Log.d("BACKEND_INFO", "App đã khởi tạo từ trước. Sẵn sàng cho UI xử lý.");
        }
    }
}