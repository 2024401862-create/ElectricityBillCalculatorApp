package com.example.electricitybillapp;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    Button btnAddBill, btnAbout;
    DBHelper dbHelper;
    BillAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        btnAddBill = findViewById(R.id.btnAddBill);
        btnAbout = findViewById(R.id.btnAbout);

        dbHelper = new DBHelper(this);

        btnAddBill.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, AddBillActivity.class));
        });

        btnAbout.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, AboutActivity.class));
        });

        loadBills();
    }

    private void loadBills() {
        Cursor cursor = dbHelper.getAllBills();
        adapter = new BillAdapter(this, cursor, dbHelper);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadBills(); // refresh list when returning from AddBillActivity
    }
}
