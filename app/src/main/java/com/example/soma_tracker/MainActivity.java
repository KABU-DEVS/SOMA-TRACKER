package com.example.soma_tracker;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class MainActivity extends AppCompatActivity {

    private View fragmentContainer;
    private View placeholderContent;
    private TextView tvPlaceholderTitle;
    private FloatingActionButton fabAdd;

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
        
        if (savedInstanceState == null) {
            loadFragment(new HomeFragment());
        }
    }

    private void initViews() {
        fragmentContainer = findViewById(R.id.fragment_container);
        placeholderContent = findViewById(R.id.placeholder_content);
        tvPlaceholderTitle = findViewById(R.id.tv_placeholder_title);
        fabAdd = findViewById(R.id.fab_add);
    }

    private void setupUI() {
        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);

        fabAdd.setOnClickListener(v -> {
            Fragment currentFragment = getSupportFragmentManager().findFragmentById(R.id.fragment_container);
            if (currentFragment instanceof HomeFragment) {
                ((HomeFragment) currentFragment).addPages(20);
                Toast.makeText(this, "Added 20 pages to your progress!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Add feature only available on Home", Toast.LENGTH_SHORT).show();
            }
        });

        bottomNav.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_home) {
                if (getSupportActionBar() != null) getSupportActionBar().setTitle(R.string.app_name);
                showFragmentContainer(true);
                loadFragment(new HomeFragment());
                fabAdd.show();
                return true;
            } else if (itemId == R.id.nav_timer) {
                if (getSupportActionBar() != null) getSupportActionBar().setTitle(R.string.nav_timer);
                showFragmentContainer(true);
                loadFragment(new TimerFragment());
                fabAdd.hide();
                return true;
            } else if (itemId == R.id.nav_library) {
                if (getSupportActionBar() != null) getSupportActionBar().setTitle(R.string.nav_library);
                showFragmentContainer(false);
                tvPlaceholderTitle.setText(R.string.nav_library);
                fabAdd.hide();
                return true;
            } else if (itemId == R.id.nav_stats) {
                if (getSupportActionBar() != null) getSupportActionBar().setTitle(R.string.nav_stats);
                showFragmentContainer(false);
                tvPlaceholderTitle.setText(R.string.nav_stats);
                fabAdd.hide();
                return true;
            }
            return false;
        });
    }

    private void showFragmentContainer(boolean show) {
        if (show) {
            fragmentContainer.setVisibility(View.VISIBLE);
            placeholderContent.setVisibility(View.GONE);
        } else {
            fragmentContainer.setVisibility(View.GONE);
            placeholderContent.setVisibility(View.VISIBLE);
        }
    }

    private void loadFragment(Fragment fragment) {
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.fragment_container, fragment);
        transaction.commit();
    }
}