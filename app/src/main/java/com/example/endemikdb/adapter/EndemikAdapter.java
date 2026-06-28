package com.example.endemikdb.adapter;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.endemikdb.DetailActivity;
import com.example.endemikdb.R;
import com.example.endemikdb.model.Endemik;

import java.util.List;

public class EndemikAdapter
        extends RecyclerView.Adapter<EndemikAdapter.ViewHolder> {

    List<Endemik> list;

    public EndemikAdapter(List<Endemik> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_endemik,
                        parent,
                        false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder,
            int position) {

        Endemik data = list.get(position);

        if (holder.txtNama != null) holder.txtNama.setText(data.getNama());
        if (holder.txtAsal != null) holder.txtAsal.setText(data.getAsal());
        if (holder.txtStatus != null) holder.txtStatus.setText(data.getStatus());

        if (holder.imgFoto != null) {
            Glide.with(holder.itemView.getContext())
                    .load(data.getFoto())
                    .into(holder.imgFoto);
        }

        holder.itemView.setOnClickListener(v -> {

            Intent intent = new Intent(
                    holder.itemView.getContext(),
                    DetailActivity.class);

            intent.putExtra("id",
                    data.getId());

            intent.putExtra("nama",
                    data.getNama());

            intent.putExtra("latin",
                    data.getNamaLatin());

            intent.putExtra("asal",
                    data.getAsal());

            intent.putExtra("status",
                    data.getStatus());

            intent.putExtra("deskripsi",
                    data.getDeskripsi());

            intent.putExtra("foto",
                    data.getFoto());


            holder.itemView.getContext()
                    .startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder
            extends RecyclerView.ViewHolder {

        TextView txtNama;
        TextView txtAsal;
        TextView txtStatus;
        ImageView imgFoto;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            txtNama = itemView.findViewById(R.id.txtNama);
            txtAsal = itemView.findViewById(R.id.txtAsal);
            txtStatus = itemView.findViewById(R.id.txtStatus);
            imgFoto = itemView.findViewById(R.id.imgFoto);
        }
    }
}