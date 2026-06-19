package com.example.soma_tracker;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.progressindicator.LinearProgressIndicator;

public class HomeFragment extends Fragment {

    private int totalHours = 12;
    private int pagesRead = 342;
    private final int dailyGoal = 500;

    private TextView tvTotalHours;
    private TextView tvPagesRead;
    private TextView tvProgressText;
    private LinearProgressIndicator progressGoal;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);
        
        tvTotalHours = view.findViewById(R.id.tv_total_hours);
        tvPagesRead = view.findViewById(R.id.tv_pages_read);
        tvProgressText = view.findViewById(R.id.tv_progress_text);
        progressGoal = view.findViewById(R.id.progress_goal);
        
        updateStats();
        
        return view;
    }

    public void addPages(int pages) {
        int oldPages = pagesRead;
        pagesRead += pages;
        if (pagesRead / 50 > oldPages / 50) {
            totalHours += 1;
        }
        updateStats();
    }

    private void updateStats() {
        if (tvTotalHours != null) tvTotalHours.setText(String.valueOf(totalHours));
        if (tvPagesRead != null) tvPagesRead.setText(String.valueOf(pagesRead));
        
        int progress = (int) ((pagesRead / (float) dailyGoal) * 100);
        if (progressGoal != null) progressGoal.setProgress(Math.min(progress, 100));
        if (tvProgressText != null) tvProgressText.setText(getString(R.string.progress_format, progress));
    }
}