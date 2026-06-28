package com.example.endemikdb;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;

import com.example.endemikdb.api.ApiService;
import com.example.endemikdb.api.RetrofitClient;
import com.example.endemikdb.database.AppDatabase;
import com.example.endemikdb.model.Endemik;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = AppDatabase.getDatabase(this);

        loadData();
    }

    private void loadData() {

        ApiService apiService =
                RetrofitClient
                        .getClient()
                        .create(ApiService.class);

        apiService.getEndemik().enqueue(new Callback<List<Endemik>>() {

            @Override
            public void onResponse(Call<List<Endemik>> call,
                                   Response<List<Endemik>> response) {

                if (response.isSuccessful()
                        && response.body() != null) {

                    if (db.endemikDao().getCount() == 0) {

                        db.endemikDao()
                                .insertAll(response.body());

                        Log.d("ROOM",
                                "Data berhasil disimpan");
                    }

                    Log.d("ROOM",
                            "Jumlah Data ROOM : "
                                    + db.endemikDao().getAll().size());

                    startActivity(
                            new Intent(
                                    MainActivity.this,
                                    HomeActivity.class));

                    finish();
                }
            }

            @Override
            public void onFailure(Call<List<Endemik>> call,
                                  Throwable t) {

                Log.e("ROOM",
                        "Error : " + t.getMessage());
            }
        });
    }

}
