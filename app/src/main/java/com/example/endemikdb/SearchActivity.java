package com.example.endemikdb;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import com.example.endemikdb.adapter.EndemikAdapter;
import com.example.endemikdb.database.AppDatabase;
import com.example.endemikdb.model.Endemik;

import java.util.ArrayList;
import java.util.List;

public class SearchActivity extends AppCompatActivity {

    EditText etSearch;
    RecyclerView rvSearch;

    EndemikAdapter adapter;
    List<Endemik> endemikList;

    AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);

        etSearch = findViewById(R.id.etSearch);
        rvSearch = findViewById(R.id.rvSearch);

        findViewById(R.id.btnBack).setOnClickListener(v -> onBackPressed());

        db = AppDatabase.getDatabase(this);

        endemikList = new ArrayList<>();

        adapter = new EndemikAdapter(endemikList);

        rvSearch.setLayoutManager(
                new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL));

        rvSearch.setAdapter(adapter);

        etSearch.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(CharSequence s,
                                          int start,
                                          int count,
                                          int after) {
            }

            @Override
            public void onTextChanged(CharSequence s,
                                      int start,
                                      int before,
                                      int count) {

                endemikList.clear();

                endemikList.addAll(
                        db.endemikDao()
                                .search(s.toString()));

                adapter.notifyDataSetChanged();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });
    }


}
