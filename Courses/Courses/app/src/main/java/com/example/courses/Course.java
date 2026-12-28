package com.example.courses;

public class Course {
    final int imageResId;
    final String name;
    final int lessons;

    public Course(int imageResId, String name, int lessons) {
        this.imageResId = imageResId;
        this.name = name;
        this.lessons = lessons;
    }
}
