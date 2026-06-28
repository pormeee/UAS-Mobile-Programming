package com.example.endemikdb;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import com.example.endemikdb.adapter.EndemikAdapter;
import com.example.endemikdb.database.AppDatabase;
import com.example.endemikdb.model.Endemik;

import java.util.List;

public class FavoriteActivity extends AppCompatActivity {

    RecyclerView rvFavorite;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorite);

        rvFavorite = findViewById(R.id.rvFavorite);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("");
        }
        toolbar.setNavigationOnClickListener(v -> onBackPressed());

        AppDatabase db =
                AppDatabase.getDatabase(this);

        List<Endemik> favoriteList =
                db.endemikDao().getFavorite();

        android.util.Log.d(
                "FAVORITE",
                "Jumlah Favorite = " + favoriteList.size());

        EndemikAdapter adapter =
                new EndemikAdapter(favoriteList);

        rvFavorite.setLayoutManager(
                new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL));

        rvFavorite.setAdapter(adapter);
    }


}
