package com.example.endemikdb;

import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.bumptech.glide.Glide;
import com.example.endemikdb.database.AppDatabase;
import com.example.endemikdb.model.Endemik;

public class DetailActivity extends AppCompatActivity {

    ImageView imgDetail;
    ImageButton btnFavorite;

    TextView txtNama,
            txtLatin,
            txtAsal,
            txtStatus,
            txtDeskripsi;

    AppDatabase db;
    Endemik endemik;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("");
        }
        toolbar.setNavigationOnClickListener(v -> onBackPressed());

        db = AppDatabase.getDatabase(this);

        imgDetail = findViewById(R.id.imgDetail);
        btnFavorite = findViewById(R.id.btnFavorite);

        txtNama = findViewById(R.id.txtNama);
        txtLatin = findViewById(R.id.txtLatin);
        txtAsal = findViewById(R.id.txtAsal);
        txtStatus = findViewById(R.id.txtStatus);
        txtDeskripsi = findViewById(R.id.txtDeskripsi);

        String id = getIntent().getStringExtra("id");

        endemik = db.endemikDao().getById(id);

        txtNama.setText(getIntent().getStringExtra("nama"));
        txtLatin.setText(getIntent().getStringExtra("latin"));
        txtAsal.setText(getIntent().getStringExtra("asal"));
        txtStatus.setText(getIntent().getStringExtra("status"));
        txtDeskripsi.setText(getIntent().getStringExtra("deskripsi"));

        Glide.with(this)
                .load(getIntent().getStringExtra("foto"))
                .into(imgDetail);

        updateFavoriteIcon();

        btnFavorite.setOnClickListener(v -> {

            endemik.setFavorite(!endemik.isFavorite());

            db.endemikDao().update(endemik);

            updateFavoriteIcon();

            Toast.makeText(
                    this,
                    endemik.isFavorite()
                            ? "Ditambahkan ke Favorite"
                            : "Dihapus dari Favorite",
                    Toast.LENGTH_SHORT
            ).show();
        });
    }

    private void updateFavoriteIcon() {

        if (endemik != null && endemik.isFavorite()) {

            btnFavorite.setImageResource(
                    android.R.drawable.btn_star_big_on);

        } else {

            btnFavorite.setImageResource(
                    android.R.drawable.btn_star_big_off);
        }
    }

}
