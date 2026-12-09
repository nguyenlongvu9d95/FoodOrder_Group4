package com.example.foodorder.ui.customer;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.foodorder.data.Session;
import com.example.foodorder.data.model.TableInfo;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        TableInfo table = Session.getTable();
        TextView text = new TextView(this);
        text.setText("Đã vào " + (table == null ? "?" : table.name) + "\nMàn thực đơn sẽ làm sau.");
        text.setTextSize(20);
        text.setPadding(48, 160, 48, 48);
        setContentView(text);
    }
}