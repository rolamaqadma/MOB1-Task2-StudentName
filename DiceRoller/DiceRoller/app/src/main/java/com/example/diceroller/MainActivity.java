package com.example.diceroller;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ImageView imageDice = findViewById(R.id.imageDice);
        Button buttonRoll = findViewById(R.id.buttonRoll);

        int[] diceImages = {
                R.drawable.dice_1, R.drawable.dice_2, R.drawable.dice_3,
                R.drawable.dice_4, R.drawable.dice_5, R.drawable.dice_6
        };
        Random random = new Random();

        buttonRoll.setOnClickListener(v -> {
            int number = random.nextInt(6) + 1;
            imageDice.setImageResource(diceImages[number - 1]);
        });
    }
}