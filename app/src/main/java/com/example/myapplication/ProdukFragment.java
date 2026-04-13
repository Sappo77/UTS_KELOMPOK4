package com.example.myapplication;

import android.os.Bundle;
import android.view.*;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.*;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class ProdukFragment extends Fragment {

    RecyclerView recyclerView;
    FloatingActionButton btnToggle;

    ProdukAdapter adapter;
    List<Produk> list;

    boolean isGrid = false;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_produk, container, false);

        recyclerView = view.findViewById(R.id.recyclerProduk);
        btnToggle = view.findViewById(R.id.btnToggle);

        list = new ArrayList<>();

        list.add(new Produk("Equaltrev", 135000, R.drawable.baju1));
        list.add(new Produk("Equaltrev", 140000, R.drawable.baju2));
        list.add(new Produk("Topi Impor", 100000, R.drawable.topi));
        list.add(new Produk("onixe inside sweater", 109000, R.drawable.baju6));
        list.add(new Produk("Tshirt", 90000, R.drawable.baju7));
        list.add(new Produk("Kaos", 90000, R.drawable.baju8));
        list.add(new Produk("Kaos Kaki", 25000, R.drawable.kaoskaki));
        list.add(new Produk("Kaos", 104000, R.drawable.baju9));
        list.add(new Produk("Jeans", 127000, R.drawable.jeans));
        list.add(new Produk("sweater", 147000, R.drawable.sweater));

        adapter = new ProdukAdapter(list);

        // Default: List
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(adapter);

        btnToggle.setOnClickListener(v -> {
            if(isGrid){
                // Ubah ke List
                recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
                btnToggle.setImageResource(android.R.drawable.ic_menu_sort_by_size);
            } else {
                // Ubah ke Grid
                recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));
                btnToggle.setImageResource(android.R.drawable.ic_dialog_dialer);
            }
            isGrid = !isGrid;
        });

        return view;
    }
}