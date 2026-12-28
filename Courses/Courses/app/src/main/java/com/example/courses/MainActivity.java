package com.example.courses;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        List<Course> courses = new ArrayList<>();
        courses.add(new Course(R.drawable.course_programming, "Programming", 24));
        courses.add(new Course(R.drawable.course_design, "Design", 18));
        courses.add(new Course(R.drawable.course_math, "Math", 30));
        courses.add(new Course(R.drawable.course_network, "Networks", 16));
        courses.add(new Course(R.drawable.course_database, "Databases", 20));
        courses.add(new Course(R.drawable.course_mobile, "Mobile Apps", 22));

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2)); // two columns
        recyclerView.setAdapter(new CourseAdapter(courses));
    }
}
