package com.example.soma_tracker;

import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.progressindicator.LinearProgressIndicator;

public class MainActivity extends AppCompatActivity {

    private int totalHours = 12;
    private int pagesRead = 342;
    private int dailyGoal = 500;

    private TextView tvTotalHours;
    private TextView tvPagesRead;
    private TextView tvProgressText;
    private LinearProgressIndicator progressGoal;
    private View homeContent;
    private View placeholderContent;
    private TextView tvPlaceholderTitle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, 0); 
            return insets;
        });

        initViews();
        setupUI();
        updateStats();
    }

    private void initViews() {
        tvTotalHours = findViewById(R.id.tv_total_hours);
        tvPagesRead = findViewById(R.id.tv_pages_read);
        tvProgressText = findViewById(R.id.tv_progress_text);
        progressGoal = findViewById(R.id.progress_goal);
        homeContent = findViewById(R.id.home_content);
        placeholderContent = findViewById(R.id.placeholder_content);
        tvPlaceholderTitle = findViewById(R.id.tv_placeholder_title);
    }

    private void updateStats() {
        tvTotalHours.setText(String.valueOf(totalHours));
        tvPagesRead.setText(String.valueOf(pagesRead));
        
        int progress = (int) ((pagesRead / (float) dailyGoal) * 100);
        progressGoal.setProgress(Math.min(progress, 100));
        tvProgressText.setText(progress + "% completed");
    }

    private void setupUI() {
        FloatingActionButton fabAdd = findViewById(R.id.fab_add);
        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);

        fabAdd.setOnClickListener(v -> {
            // Logic fix: Actually increment something to show it works
            int oldPages = pagesRead;
            pagesRead += 20;
            if (pagesRead / 50 > oldPages / 50) {
                totalHours += 1;
            }
            updateStats();
            Toast.makeText(this, "Added 20 pages to your progress!", Toast.LENGTH_SHORT).show();
        });

        bottomNav.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_home) {
                getSupportActionBar().setTitle(R.string.app_name);
                homeContent.setVisibility(View.VISIBLE);
                placeholderContent.setVisibility(View.GONE);
                fabAdd.show();
                return true;
            } else if (itemId == R.id.nav_library) {
                getSupportActionBar().setTitle(R.string.nav_library);
                homeContent.setVisibility(View.GONE);
                placeholderContent.setVisibility(View.VISIBLE);
                tvPlaceholderTitle.setText(R.string.nav_library);
                fabAdd.hide();
                return true;
            } else if (itemId == R.id.nav_stats) {
                getSupportActionBar().setTitle(R.string.nav_stats);
                homeContent.setVisibility(View.GONE);
                placeholderContent.setVisibility(View.VISIBLE);
                tvPlaceholderTitle.setText(R.string.nav_stats);
                fabAdd.hide();
                return true;
            }
            return false;
        });
    }
}
