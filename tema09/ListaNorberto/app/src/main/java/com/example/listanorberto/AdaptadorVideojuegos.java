package com.example.listanorberto;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.ArrayList;
public class AdaptadorVideojuegos extends RecyclerView.Adapter<AdaptadorVideojuegos.ViewHolder> {
    // La lista de datos que va a pintar
    private final ArrayList<VideoJuegos> videojuego;
    public AdaptadorVideojuegos(ArrayList<VideoJuegos> videojuego) {
        this.videojuego = videojuego;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View fila = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.fila_videojuego, parent, false);
        return new ViewHolder(fila);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        VideoJuegos videojuegos = videojuego.get(position);
        holder.tvTitulo.setText(videojuegos.getTitulo());
        holder.tvSubtitulo.setText(videojuegos.getPlataforma());
        Glide.with(holder.itemView).load(videojuegos.getImagen()).into(holder.ivImagen);

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), DetalleActivity.class);
            intent.putExtra(DetalleActivity.EXTRA_ID, videojuegos.getId());
            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return videojuego.size();
    }


    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivImagen;
        TextView tvTitulo;
        TextView tvSubtitulo;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivImagen = itemView.findViewById(R.id.ivImagen);
            tvTitulo = itemView.findViewById(R.id.tvTitulo);
            tvSubtitulo = itemView.findViewById(R.id.tvSubtitulo);
        }
    }
}