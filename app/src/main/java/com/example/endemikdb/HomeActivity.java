package com.example.endemikdb;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class HomeActivity extends AppCompatActivity {

    BottomNavigationView bottomNav;

    ImageButton btnFavorite;
    ImageButton btnSearch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        bottomNav = findViewById(R.id.bottomNav);

        btnFavorite = findViewById(R.id.btnFavorite);
        btnSearch = findViewById(R.id.btnSearch);

        loadFragment(new HewanFragment());

        btnFavorite.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            HomeActivity.this,
                            FavoriteActivity.class);

            startActivity(intent);
        });

        btnSearch.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            HomeActivity.this,
                            SearchActivity.class);

            startActivity(intent);
        });

        bottomNav.setOnItemSelectedListener(item -> {

            if (item.getItemId() == R.id.menuHewan) {

                loadFragment(new HewanFragment());

            } else if (item.getItemId() == R.id.menuTumbuhan) {

                loadFragment(new TumbuhanFragment());
            }

            return true;
        });
    }

    private void loadFragment(Fragment fragment) {

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.frameContainer, fragment)
                .commit();
    }

}
