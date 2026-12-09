package com.example.foodorder.ui.admin;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class AdminActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        TextView text = new TextView(this);
        text.setText("Đã vào chế độ nhân viên.\nMàn quản lý sẽ làm sau.");
        text.setTextSize(20);
        text.setPadding(48, 160, 48, 48);
        setContentView(text);
    }
}