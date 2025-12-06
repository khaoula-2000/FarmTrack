package com.example.farmtrack.ui.dashboard;


import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

import com.example.farmtrack.R;

public class DashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        Button btnLogFeed = findViewById(R.id.btnLogFeed);
        Button btnRecordSale = findViewById(R.id.btnRecordSale);

        btnLogFeed.setOnClickListener(v -> {
            // TODO: ouvrir page LogFeed
        });

        btnRecordSale.setOnClickListener(v -> {
            // TODO: ouvrir page RecordSale
        });
    }
}
