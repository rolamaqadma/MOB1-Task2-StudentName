package com.example.lemonade;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private int step = 1;          // 1 tree, 2 lemon, 3 lemonade, 4 empty glass
    private int squeezesLeft = 0;
    private ImageView imageStep;
    private TextView textStep;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        imageStep = findViewById(R.id.imageStep);
        textStep = findViewById(R.id.textStep);

        // Keep the progress after rotating the screen.
        if (savedInstanceState != null) {
            step = savedInstanceState.getInt("step", 1);
            squeezesLeft = savedInstanceState.getInt("squeezes", 0);
        }
        showStep();

        imageStep.setOnClickListener(v -> nextAction());
    }

    private void nextAction() {
        if (step == 1) {
            squeezesLeft = new Random().nextInt(3) + 2; // 2 to 4 taps
            step = 2;
        } else if (step == 2) {
            squeezesLeft--;
            if (squeezesLeft == 0) {
                step = 3;
            }
        } else if (step == 3) {
            step = 4;
        } else {
            step = 1;
        }
        showStep();
    }

    private void showStep() {
        if (step == 1) {
            imageStep.setImageResource(R.drawable.lemon_tree);
            textStep.setText("Tap the lemon tree to pick a lemon");
        } else if (step == 2) {
            imageStep.setImageResource(R.drawable.lemon);
            textStep.setText("Keep tapping the lemon to squeeze it");
        } else if (step == 3) {
            imageStep.setImageResource(R.drawable.lemonade);
            textStep.setText("Tap the lemonade to drink it");
        } else {
            imageStep.setImageResource(R.drawable.empty_glass);
            textStep.setText("Tap the empty glass to start again");
        }
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("step", step);
        outState.putInt("squeezes", squeezesLeft);
    }
}