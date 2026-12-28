package com.example.tipcalculator;


import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private EditText editBill;
    private EditText editPercent;
    private SwitchCompat switchRound;
    private TextView textTip;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editBill = findViewById(R.id.editBill);
        editPercent = findViewById(R.id.editPercent);
        switchRound = findViewById(R.id.switchRound);
        textTip = findViewById(R.id.textTip);

        // Recalculate on every change in either field.
        TextWatcher watcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) { }

            @Override
            public void afterTextChanged(Editable s) {
                calculateTip();
            }
        };
        editBill.addTextChangedListener(watcher);
        editPercent.addTextChangedListener(watcher);
        switchRound.setOnCheckedChangeListener((button, isChecked) -> calculateTip());

        calculateTip();
    }

    private void calculateTip() {
        double bill = readNumber(editBill);
        double percent = readNumber(editPercent);
        double tip = bill * percent / 100;

        if (switchRound.isChecked()) {
            tip = Math.ceil(tip);
        }

        textTip.setText(String.format(Locale.US, "Tip amount: %.2f", tip));
    }

    // An empty or incomplete field counts as 0, so the app does not crash.
    private double readNumber(EditText field) {
        try {
            return Double.parseDouble(field.getText().toString());
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}