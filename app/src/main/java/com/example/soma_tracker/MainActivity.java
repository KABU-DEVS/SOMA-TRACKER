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

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, 0); // Bottom padding handled by BottomNav
            return insets;
        });

        setupUI();
    }

    private void setupUI() {
        FloatingActionButton fabAdd = findViewById(R.id.fab_add);
        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);

        fabAdd.setOnClickListener(v -> {
            Toast.makeText(this, "Add new activity clicked", Toast.LENGTH_SHORT).show();
            // TODO: Open dialog or new activity to add entry
        });

        bottomNav.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_home) {
                // Already on Home
                return true;
            } else if (itemId == R.id.nav_library) {
                Toast.makeText(this, "Library clicked", Toast.LENGTH_SHORT).show();
                return true;
            } else if (itemId == R.id.nav_stats) {
                Toast.makeText(this, "Stats clicked", Toast.LENGTH_SHORT).show();
                return true;
            }
            return false;
        });
    }
}
