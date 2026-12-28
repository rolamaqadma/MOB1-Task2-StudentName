package com.example.affirmations;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        List<Affirmation> items = new ArrayList<>();
        items.add(new Affirmation(R.drawable.img_sun, "Today is a new chance to begin."));
        items.add(new Affirmation(R.drawable.img_mountain, "I can reach my goals step by step."));
        items.add(new Affirmation(R.drawable.img_heart, "I am kind to myself."));
        items.add(new Affirmation(R.drawable.img_plant, "I grow a little every day."));
        items.add(new Affirmation(R.drawable.img_star, "My effort makes a difference."));

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(new AffirmationAdapter(items));
    }
}
