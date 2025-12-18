package com.example.electricitybillapp;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class AddBillActivity extends AppCompatActivity {

    Spinner spinnerMonth;
    EditText etUnit;
    RadioGroup radioGroupRebate;
    TextView tvTotal, tvFinal;
    Button btnCalculate, btnSave;
    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_bill);

        spinnerMonth = findViewById(R.id.spinnerMonth);
        etUnit = findViewById(R.id.etUnit);
        radioGroupRebate = findViewById(R.id.radioGroupRebate);
        tvTotal = findViewById(R.id.tvTotal);
        tvFinal = findViewById(R.id.tvFinal);
        btnCalculate = findViewById(R.id.btnCalculate);
        btnSave = findViewById(R.id.btnSave);

        dbHelper = new DBHelper(this);

        // Populate spinner with months
        ArrayAdapter<String> monthAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item,
                new String[]{"January","February","March","April","May","June",
                        "July","August","September","October","November","December"});
        monthAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerMonth.setAdapter(monthAdapter);

        btnCalculate.setOnClickListener(v -> calculateBill());
        btnSave.setOnClickListener(v -> saveBill());
    }

    private void calculateBill() {
        String unitStr = etUnit.getText().toString().trim();
        if (unitStr.isEmpty()) {
            Toast.makeText(this, "Please enter electricity unit", Toast.LENGTH_SHORT).show();
            return;
        }

        double units = Double.parseDouble(unitStr);
        double rebate = getSelectedRebate();
        double total = calculateTotalCharges(units);
        double finalCost = total - (total * rebate / 100.0);

        tvTotal.setText(String.format("%.2f", total));
        tvFinal.setText(String.format("%.2f", finalCost));
    }

    private double getSelectedRebate() {
        int selectedId = radioGroupRebate.getCheckedRadioButtonId();
        if (selectedId == R.id.radioRebate0) return 0;
        if (selectedId == R.id.radioRebate1) return 1;
        if (selectedId == R.id.radioRebate2) return 2;
        if (selectedId == R.id.radioRebate3) return 3;
        if (selectedId == R.id.radioRebate4) return 4;
        if (selectedId == R.id.radioRebate5) return 5;
        return 0;
    }

    private double calculateTotalCharges(double units) {
        double total = 0;
        int remaining = (int) units;

        if (remaining > 0) {
            int block1 = Math.min(remaining, 200);
            total += block1 * 0.218;
            remaining -= block1;
        }
        if (remaining > 0) {
            int block2 = Math.min(remaining, 100);
            total += block2 * 0.334;
            remaining -= block2;
        }
        if (remaining > 0) {
            int block3 = Math.min(remaining, 300);
            total += block3 * 0.516;
            remaining -= block3;
        }
        if (remaining > 0) {
            total += remaining * 0.546;
        }
        return total;
    }

    private void saveBill() {
        String month = spinnerMonth.getSelectedItem().toString();

        if (dbHelper.isMonthExist(month)) {
            Toast.makeText(this, "Bill for " + month + " already exists!", Toast.LENGTH_SHORT).show();
            return;
        }

        String unitStr = etUnit.getText().toString().trim();
        if (unitStr.isEmpty()) {
            Toast.makeText(this, "Please enter electricity unit", Toast.LENGTH_SHORT).show();
            return;
        }

        double units = Double.parseDouble(unitStr);
        double total = Double.parseDouble(tvTotal.getText().toString());
        double finalCost = Double.parseDouble(tvFinal.getText().toString());
        double rebate = getSelectedRebate();

        dbHelper.insertBill(month, units, total, rebate, finalCost);
        Toast.makeText(this, "Bill saved successfully", Toast.LENGTH_SHORT).show();
        finish(); // return to MainActivity
    }
}
