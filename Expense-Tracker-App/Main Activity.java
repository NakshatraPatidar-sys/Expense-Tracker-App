package com.example.expensetracker;

import android.database.Cursor;
import android.os.Bundle;
import android.view.*;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    DatabaseHelper db;
    ListView listView;
    TextView totalText;
    ArrayAdapter<String> adapter;
    ArrayList<String> list;
    ArrayList<Integer> ids;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = new DatabaseHelper(this);
        listView = findViewById(R.id.listView);
        totalText = findViewById(R.id.totalText);

        loadData();

        listView.setOnItemLongClickListener((parent, view, position, id) -> {
            db.deleteData(ids.get(position));
            loadData();
            return true;
        });

        findViewById(R.id.btnAdd).setOnClickListener(v -> {
            startActivity(new Intent(this, AddExpenseActivity.class));
        });
    }

    void loadData() {
        list = new ArrayList<>();
        ids = new ArrayList<>();

        Cursor c = db.getData();
        while (c.moveToNext()) {
            ids.add(c.getInt(0));
            list.add("₹" + c.getInt(1) + " - " + c.getString(2) + " (" + c.getString(3) + ")");
        }

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, list);
        listView.setAdapter(adapter);

        totalText.setText("Total: ₹" + db.getTotal());
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadData();
    }
}