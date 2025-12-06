package com.example.farmtrack.ui.animal;

import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.farmtrack.data.database.DatabaseHelper;
import com.example.farmtrack.R;

public class AddAnimalActivity extends AppCompatActivity {

    private EditText inputName, inputSpecies, inputAge, inputWeight, inputStatus;
    private DatabaseHelper helper;
    private int editId = -1;

    @Override
    protected void onCreate(Bundle s) {
        super.onCreate(s);
        setContentView(R.layout.activity_add_animal);

        helper = new DatabaseHelper(this);

        // ✔ IDs corrects
        inputName = findViewById(R.id.inputName);
        inputSpecies = findViewById(R.id.inputSpecies);
        inputAge = findViewById(R.id.inputAge);
        inputWeight = findViewById(R.id.inputWeight);
        inputStatus = findViewById(R.id.inputHealth);

        Button btnSave = findViewById(R.id.btnSaveAnimal);

        // ✔ Mode Edition
        Intent i = getIntent();
        if (i.hasExtra("edit_id")) {
            editId = i.getIntExtra("edit_id", -1);
            loadForEdit(editId);
        }

        btnSave.setOnClickListener(v -> saveAnimal());
    }

    private void saveAnimal() {
        String name = inputName.getText().toString().trim();
        String species = inputSpecies.getText().toString().trim();
        String ageS = inputAge.getText().toString().trim();
        String weightS = inputWeight.getText().toString().trim();
        String status = inputStatus.getText().toString().trim();

        if (TextUtils.isEmpty(name)) {
            Toast.makeText(this, "Enter name", Toast.LENGTH_SHORT).show();
            return;
        }

        SQLiteDatabase db = helper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.A_NAME, name);
        values.put(DatabaseHelper.A_SPECIES, species);
        values.put(DatabaseHelper.A_AGE, ageS.isEmpty() ? 0 : Integer.parseInt(ageS));
        values.put(DatabaseHelper.A_WEIGHT, weightS.isEmpty() ? 0 : Double.parseDouble(weightS));
        values.put(DatabaseHelper.A_STATUS, status);
        values.put(DatabaseHelper.A_DATE, java.time.LocalDate.now().toString());

        if (editId == -1) {
            long row = db.insert(DatabaseHelper.TABLE_ANIMALS, null, values);
            if (row != -1) {
                Toast.makeText(this, "Added", Toast.LENGTH_SHORT).show();
                setResult(RESULT_OK);
                finish();
            }
        } else {
            int r = db.update(DatabaseHelper.TABLE_ANIMALS, values,
                    DatabaseHelper.A_ID + "=?", new String[]{String.valueOf(editId)});
            if (r > 0) {
                Toast.makeText(this, "Updated", Toast.LENGTH_SHORT).show();
                setResult(RESULT_OK);
                finish();
            }
        }
    }

    private void loadForEdit(int id) {
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor c = db.query(DatabaseHelper.TABLE_ANIMALS, null,
                DatabaseHelper.A_ID + "=?", new String[]{String.valueOf(id)},
                null, null, null);

        if (c.moveToFirst()) {
            inputName.setText(c.getString(c.getColumnIndexOrThrow(DatabaseHelper.A_NAME)));
            inputSpecies.setText(c.getString(c.getColumnIndexOrThrow(DatabaseHelper.A_SPECIES)));
            inputAge.setText(String.valueOf(c.getInt(c.getColumnIndexOrThrow(DatabaseHelper.A_AGE))));
            inputWeight.setText(String.valueOf(c.getDouble(c.getColumnIndexOrThrow(DatabaseHelper.A_WEIGHT))));
            inputStatus.setText(c.getString(c.getColumnIndexOrThrow(DatabaseHelper.A_STATUS)));
        }
        c.close();
    }
}
