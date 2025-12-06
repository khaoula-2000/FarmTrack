package com.example.farmtrack.ui.animal;

import android.app.AlertDialog;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.farmtrack.R;
import com.example.farmtrack.data.database.DatabaseHelper;
import com.example.farmtrack.data.model.Animal;
import com.example.farmtrack.ui.animal.adapter.AnimalAdapter;

import java.util.ArrayList;

public class AnimalListActivity extends AppCompatActivity {

    private DatabaseHelper helper;
    private ArrayList<Animal> animals = new ArrayList<>();
    private AnimalAdapter adapter;
    private static final int REQ_ADD = 100;
    private static final int REQ_DETAILS = 101;

    @Override
    protected void onCreate(@Nullable Bundle s) {
        super.onCreate(s);
        setContentView(R.layout.activity_animal_list);

        helper = new DatabaseHelper(this);

        RecyclerView rv = findViewById(R.id.rvAnimals);
        rv.setLayoutManager(new LinearLayoutManager(this));

        adapter = new AnimalAdapter(this, animals, new AnimalAdapter.Callback() {
            @Override
            public void onItemClick(Animal animal) {
                Intent i = new Intent(AnimalListActivity.this, AnimalDetailsActivity.class);
                i.putExtra("animal_id", animal.getId());   // ✔ FIX
                startActivityForResult(i, REQ_DETAILS);
            }

            @Override
            public void onMoreClick(Animal animal, View anchor) {
                showMoreDialog(animal);
            }
        });

        rv.setAdapter(adapter);

        findViewById(R.id.btnAddAnimal).setOnClickListener(v ->
                startActivityForResult(new Intent(this, AddAnimalActivity.class), REQ_ADD)
        );

        findViewById(R.id.fabAddAnimal).setOnClickListener(v ->
                startActivityForResult(new Intent(this, AddAnimalActivity.class), REQ_ADD)
        );

        loadAnimals();
    }

    private void showMoreDialog(Animal a) {
        String[] items = {"Edit", "Delete"};

        new AlertDialog.Builder(this)
                .setItems(items, (dialog, which) -> {
                    if (which == 0) { // Edit
                        Intent i = new Intent(AnimalListActivity.this, AddAnimalActivity.class);
                        i.putExtra("edit_id", a.getId());  // ✔ FIX
                        startActivityForResult(i, REQ_ADD);

                    } else { // Delete
                        confirmDelete(a);
                    }
                })
                .show();
    }

    private void confirmDelete(Animal a) {
        new AlertDialog.Builder(this)
                .setTitle("Delete")
                .setMessage("Delete " + a.getName() + "?")   // ✔ FIX
                .setPositiveButton("Yes", (d, w) -> {
                    SQLiteDatabase db = helper.getWritableDatabase();
                    int r = db.delete(
                            DatabaseHelper.TABLE_ANIMALS,
                            DatabaseHelper.A_ID + "=?",
                            new String[]{String.valueOf(a.getId())}  // ✔ FIX
                    );

                    if (r > 0) {
                        Toast.makeText(this, "Deleted", Toast.LENGTH_SHORT).show();
                        loadAnimals();
                    }
                })
                .setNegativeButton("No", null)
                .show();
    }

    private void loadAnimals() {
        animals.clear();

        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor c = db.query(
                DatabaseHelper.TABLE_ANIMALS,
                null,
                null,
                null,
                null,
                null,
                DatabaseHelper.A_ID + " DESC"
        );

        while (c.moveToNext()) {
            Animal a = new Animal();

            a.setId(c.getInt(c.getColumnIndexOrThrow(DatabaseHelper.A_ID)));
            a.setName(c.getString(c.getColumnIndexOrThrow(DatabaseHelper.A_NAME)));
            a.setSpecies(c.getString(c.getColumnIndexOrThrow(DatabaseHelper.A_SPECIES)));
            a.setStatus(c.getString(c.getColumnIndexOrThrow(DatabaseHelper.A_STATUS)));
            a.setDateAdded(c.getString(c.getColumnIndexOrThrow(DatabaseHelper.A_DATE)));

            animals.add(a);
        }

        c.close();
        adapter.notifyDataSetChanged();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQ_ADD || requestCode == REQ_DETAILS) {
            loadAnimals();
        }
    }
}
