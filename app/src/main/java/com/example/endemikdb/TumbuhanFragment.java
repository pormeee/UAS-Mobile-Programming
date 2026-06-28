package com.example.endemikdb;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import com.example.endemikdb.adapter.EndemikAdapter;
import com.example.endemikdb.database.AppDatabase;
import com.example.endemikdb.model.Endemik;

import java.util.List;

public class TumbuhanFragment extends Fragment {

    @Override
    public View onCreateView(
            LayoutInflater inflater,
            ViewGroup container,
            Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_tumbuhan,
                container,
                false);

        RecyclerView rv =
                view.findViewById(R.id.rvFragment);

        AppDatabase db =
                AppDatabase.getDatabase(requireContext());

        List<Endemik> list =
                db.endemikDao().getTumbuhan();

        EndemikAdapter adapter =
                new EndemikAdapter(list);

        rv.setLayoutManager(
                new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL));

        rv.setAdapter(adapter);

        return view;
    }

}
