package com.example.myapplication;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ProdukAdapter extends RecyclerView.Adapter<ProdukAdapter.ViewHolder> {

    List<Produk> list;

    public ProdukAdapter(List<Produk> list) {
        this.list = list;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        ImageView imgProduk;
        TextView tvNama, tvHarga;

        public ViewHolder(View itemView) {
            super(itemView);

            imgProduk = itemView.findViewById(R.id.imgProduk);
            tvNama = itemView.findViewById(R.id.tvNama);
            tvHarga = itemView.findViewById(R.id.tvHarga);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_produk, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Produk produk = list.get(position);

        holder.tvNama.setText(produk.getNama());
        holder.tvHarga.setText("Rp " + produk.getHarga());
        holder.imgProduk.setImageResource(produk.getGambar());
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}