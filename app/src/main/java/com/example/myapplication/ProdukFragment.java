package com.example.myapplication;

import android.os.Bundle;
import android.view.*;
import android.widget.Button;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.*;

import java.util.ArrayList;
import java.util.List;

public class ProdukFragment extends Fragment {

    RecyclerView recyclerView;
    Button btnToggle;

    ProdukAdapter adapter;
    List<produk> list;

    boolean isGrid = false;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_produk, container, false);

        recyclerView = view.findViewById(R.id.recyclerProduk);
        btnToggle = view.findViewById(R.id.btnToggle);

        list = new ArrayList<>();

        list.add(new produk("Equaltrev", 135000, R.drawable.baju1));
        list.add(new produk("Equaltrev", 140000, R.drawable.baju2));
        list.add(new produk("Topi Impor", 100000, R.drawable.topi));

        adapter = new ProdukAdapter(list);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(adapter);

        btnToggle.setOnClickListener(v -> {
            if(isGrid){
                recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
                btnToggle.setText("Ubah Grid");
            } else {
                recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));
                btnToggle.setText("Ubah List");
            }
            isGrid = !isGrid;
        });

        return view;
    }
}