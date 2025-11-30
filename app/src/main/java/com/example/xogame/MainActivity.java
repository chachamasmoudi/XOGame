package com.example.xogame;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etPlayerXName, etPlayerOName;
    private RadioGroup rgFirstPlayer;
    private Spinner spTournamentSize;
    private SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        preferences = getSharedPreferences("XOGame", MODE_PRIVATE);
        initializeViews();
        setupSpinner();
        setupClickListeners();
        loadSavedData();
    }

    private void initializeViews() {
        etPlayerXName = findViewById(R.id.etPlayerXName);
        etPlayerOName = findViewById(R.id.etPlayerOName);
        rgFirstPlayer = findViewById(R.id.rgFirstPlayer);
        spTournamentSize = findViewById(R.id.spTournamentSize);
    }

    private void setupSpinner() {
        String[] tournamentSizes = {"5 parties", "10 parties", "15 parties"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, tournamentSizes);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spTournamentSize.setAdapter(adapter);
    }

    private void setupClickListeners() {
        findViewById(R.id.btnStartTournament).setOnClickListener(v -> startTournament());
        findViewById(R.id.btnRules).setOnClickListener(v -> showRules());
        findViewById(R.id.btnScores).setOnClickListener(v -> showScores());
    }

    private void loadSavedData() {
        etPlayerXName.setText(preferences.getString("playerXName", ""));
        etPlayerOName.setText(preferences.getString("playerOName", ""));
    }

    private void startTournament() {
        String playerX = etPlayerXName.getText().toString().trim();
        String playerO = etPlayerOName.getText().toString().trim();

        if (playerX.isEmpty() || playerO.isEmpty()) {
            Toast.makeText(this, "Veuillez entrer les noms des deux joueurs", Toast.LENGTH_SHORT).show();
            return;
        }

        // Sauvegarder les noms
        SharedPreferences.Editor editor = preferences.edit();
        editor.putString("playerXName", playerX);
        editor.putString("playerOName", playerO);
        editor.apply();

        int selectedSize = spTournamentSize.getSelectedItemPosition();
        int tournamentSize = 5;
        switch (selectedSize) {
            case 0: tournamentSize = 5; break;
            case 1: tournamentSize = 10; break;
            case 2: tournamentSize = 15; break;
        }

        String firstPlayer = rgFirstPlayer.getCheckedRadioButtonId() == R.id.rbPlayerX ? "X" : "O";

        Intent intent = new Intent(this, GameActivity.class);
        intent.putExtra("playerXName", playerX);
        intent.putExtra("playerOName", playerO);
        intent.putExtra("tournamentSize", tournamentSize);
        intent.putExtra("firstPlayer", firstPlayer);
        startActivity(intent);
    }

    private void showRules() {
        Intent intent = new Intent(this, RulesActivity.class);
        startActivity(intent);
    }

    private void showScores() {
        Intent intent = new Intent(this, ScoresActivity.class);
        startActivity(intent);
    }
}