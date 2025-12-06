package com.example.farmtrack;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import com.example.farmtrack.data.model.User;
import com.example.farmtrack.ui.animal.AnimalListActivity;
import com.example.farmtrack.ui.dashboard.DashboardActivity;

import java.util.Calendar;

public class SignUpActivity extends AppCompatActivity {

    EditText inputNom, inputEmail, inputMotDePasse, inputDateNaissance;
    Spinner spinnerSexe;
    Button btnSignUp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up);

        inputNom = findViewById(R.id.editNomUser);
        inputEmail = findViewById(R.id.editEmail);
        inputMotDePasse = findViewById(R.id.editPassword);
        inputDateNaissance = findViewById(R.id.inputDateNaissance);
        spinnerSexe = findViewById(R.id.spinnerSexe);
        btnSignUp = findViewById(R.id.btnSignUp);

        // Remplir le Spinner
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.sexe_array,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerSexe.setAdapter(adapter);

        // DatePicker
        inputDateNaissance.setOnClickListener(v -> showDatePicker());

        // Clic sur le bouton Sign Up

        btnSignUp.setOnClickListener(v -> {

            // ➤ Ici tu fais la validation + enregistrement dans la BD

            // ➤ Puis tu lances le dashboard
            Intent intent = new Intent(SignUpActivity.this, DashboardActivity.class);
            startActivity(intent);

            // Pour empêcher retour au signup
            finish();
        });
    }

    private void showDatePicker() {
        final Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog dialog = new DatePickerDialog(
                this,
                (view, y, m, d) -> inputDateNaissance.setText(d + "/" + (m+1) + "/" + y),
                year, month, day
        );
        dialog.show();
    }

    private void createUser() {
        String nom = inputNom.getText().toString();
        String email = inputEmail.getText().toString();
        String mdp = inputMotDePasse.getText().toString();
        String date = inputDateNaissance.getText().toString();
        String sexe = spinnerSexe.getSelectedItem().toString();

        User user = new User(
                0,
                nom,
                email,
                mdp,
                date,
                sexe,
                null
        );

        Toast.makeText(this, "Utilisateur créé : " + user.getNomUser(), Toast.LENGTH_SHORT).show();
    }




}
