package com.example.lab2_activity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Khai báo Tag để lọc trong Logcat
    private static final String TAG = "Lifecycle";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Ghi log
        Log.d(TAG, "Hàm onCreate được gọi");

        /* =========================================================
           VÍ DỤ VỀ INTENT (Yêu cầu cuối cùng của bài Lab)
           (Mình comment lại để app không tự động chạy lúc mới mở)
           ========================================================= */

        // 1. Ví dụ Explicit Intent (Chuyển sang một Activity khác có tên là SecondActivity)
        // Intent explicitIntent = new Intent(MainActivity.this, SecondActivity.class);
        // startActivity(explicitIntent);

        // 2. Ví dụ Implicit Intent (Mở trình duyệt web truy cập Google)
        // Intent implicitIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com"));
        // startActivity(implicitIntent);
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "Hàm onStart được gọi");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "Hàm onResume được gọi");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "Hàm onPause được gọi");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "Hàm onStop được gọi");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "Hàm onDestroy được gọi");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.d(TAG, "Hàm onRestart được gọi");
    }
}