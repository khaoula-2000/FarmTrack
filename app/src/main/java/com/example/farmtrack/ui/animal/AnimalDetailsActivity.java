package com.example.farmtrack.ui.animal;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.farmtrack.R;
import com.example.farmtrack.data.database.DatabaseHelper;
import com.example.farmtrack.data.model.HealthRecord;
import com.example.farmtrack.ui.animal.adapter.RecordAdapter;

import java.util.ArrayList;

public class AnimalDetailsActivity extends AppCompatActivity {

    private DatabaseHelper helper;
    private int animalId;

    private TextView tvSpecies, tvAge, tvWeight, tvStatus, tvName;
    private ArrayList<HealthRecord> records = new ArrayList<>();
    private RecordAdapter recordAdapter;

    // Nouveau système pour remplacer startActivityForResult
    private final ActivityResultLauncher<Intent> addRecordLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(),
                    result -> loadRecords());

    @Override
    protected void onCreate(@Nullable Bundle s) {
        super.onCreate(s);
        setContentView(R.layout.activity_animal_details);
        helper = new DatabaseHelper(this);

        // Views
        tvName = findViewById(R.id.tvName);
        tvSpecies = findViewById(R.id.tvSpecies);
        tvAge = findViewById(R.id.tvAge);
        tvWeight = findViewById(R.id.tvWeight);
        tvStatus = findViewById(R.id.tvHealthStatus);
        Button btnAdd = findViewById(R.id.btnAddRecord);

        // RecyclerView
        RecyclerView rv = findViewById(R.id.rvRecords);
        rv.setLayoutManager(new LinearLayoutManager(this));
        recordAdapter = new RecordAdapter(this, records, r -> {
            // future: open record detail
        });
        rv.setAdapter(recordAdapter);

        // Get animal ID
        Intent i = getIntent();
        animalId = i.getIntExtra("animal_id", -1);

        // Load data
        loadAnimal();
        loadRecords();

        // Add record
        btnAdd.setOnClickListener(v -> {
          //  Intent j = new Intent(AnimalDetailsActivity.this, AddRecordActivity.class);
            //j.putExtra("animal_id", animalId);
            //addRecordLauncher.launch(j);
        });
    }

    private void loadAnimal() {
        SQLiteDatabase db = helper.getReadableDatabase();

        try (Cursor c = db.query(DatabaseHelper.TABLE_ANIMALS,
                null,
                DatabaseHelper.A_ID + "=?",
                new String[]{String.valueOf(animalId)},
                null, null, null)) {

            if (c.moveToFirst()) {
                tvName.setText(c.getString(c.getColumnIndexOrThrow(DatabaseHelper.A_NAME)));
                tvSpecies.setText("Species : " + c.getString(c.getColumnIndexOrThrow(DatabaseHelper.A_SPECIES)));
                tvAge.setText("Age : " + c.getInt(c.getColumnIndexOrThrow(DatabaseHelper.A_AGE)) + " years");
                tvWeight.setText("Weight : " + c.getDouble(c.getColumnIndexOrThrow(DatabaseHelper.A_WEIGHT)) + " kg");
                tvStatus.setText("Health : " + c.getString(c.getColumnIndexOrThrow(DatabaseHelper.A_STATUS)));
            }
        }
    }

    private void loadRecords() {
        records.clear();
        SQLiteDatabase db = helper.getReadableDatabase();

        try (Cursor c = db.query(DatabaseHelper.TABLE_HEALTH,
                null,
                DatabaseHelper.H_ANIMAL_ID + "=?",
                new String[]{String.valueOf(animalId)},
                null, null,
                DatabaseHelper.H_ID + " DESC")) {

            while (c.moveToNext()) {
                HealthRecord r = new HealthRecord();
                r.setId(c.getInt(c.getColumnIndexOrThrow(DatabaseHelper.H_ID)));
                r.setAnimalId( c.getInt(c.getColumnIndexOrThrow(DatabaseHelper.H_ANIMAL_ID)));
                r.setTitle(c.getString(c.getColumnIndexOrThrow(DatabaseHelper.H_TITLE)));
                r.setDate(c.getString(c.getColumnIndexOrThrow(DatabaseHelper.H_DATE)));
                r.setDate(c.getString(c.getColumnIndexOrThrow(DatabaseHelper.H_DETAILS)));
                records.add(r);
            }
        }

        recordAdapter.notifyDataSetChanged();
    }
}
