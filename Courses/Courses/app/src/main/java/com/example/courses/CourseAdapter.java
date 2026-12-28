package com.example.courses;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CourseAdapter extends RecyclerView.Adapter<CourseAdapter.CourseHolder> {

    private final List<Course> courses;

    public CourseAdapter(List<Course> courses) {
        this.courses = courses;
    }

    static class CourseHolder extends RecyclerView.ViewHolder {
        final ImageView image;
        final TextView name;
        final TextView count;

        CourseHolder(View view) {
            super(view);
            image = view.findViewById(R.id.imageCourse);
            name = view.findViewById(R.id.textName);
            count = view.findViewById(R.id.textCount);
        }
    }

    @NonNull
    @Override
    public CourseHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_course, parent, false);
        return new CourseHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CourseHolder holder, int position) {
        Course course = courses.get(position);
        holder.image.setImageResource(course.imageResId);
        holder.name.setText(course.name);
        holder.count.setText(String.valueOf(course.lessons));
    }

    @Override
    public int getItemCount() {
        return courses.size();
    }
}
