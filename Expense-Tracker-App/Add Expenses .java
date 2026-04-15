package com.example.expensetracker;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class AddExpenseActivity extends AppCompatActivity {

    EditText amount, category, date;
    Button save;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add);

        amount = findViewById(R.id.amount);
        category = findViewById(R.id.category);
        date = findViewById(R.id.date);
        save = findViewById(R.id.save);

        db = new DatabaseHelper(this);

        date.setOnClickListener(v -> {
            Calendar cal = Calendar.getInstance();
            new DatePickerDialog(this, (view, y, m, d) -> {
                date.setText(d + "/" + (m+1) + "/" + y);
            }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show();
        });

        save.setOnClickListener(v -> {
            int amt = Integer.parseInt(amount.getText().toString());
            String cat = category.getText().toString();
            String dt = date.getText().toString();

            db.insertData(amt, cat, dt);
            Toast.makeText(this, "Saved", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}