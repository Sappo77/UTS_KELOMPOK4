package com.example.myapplication;

import android.os.Bundle;
import android.os.Handler;
import android.view.*;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {

    ViewPager2 viewPager;
    Handler handler = new Handler();

    List<Integer> bannerList;
    int currentPage = 0;

    RecyclerView rvProdukHome;
    ProdukAdapter produkAdapter;
    List<produk> listProdukPopuler;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_home, container, false);

        // --- Bagian Banner (Tetap) ---
        viewPager = view.findViewById(R.id.viewPagerBanner);

        bannerList = new ArrayList<>();
        bannerList.add(R.drawable.banner1);
        bannerList.add(R.drawable.banner2);
        bannerList.add(R.drawable.banner3);

        BannerAdapter adapter = new BannerAdapter(bannerList);
        viewPager.setAdapter(adapter);

        autoSlide();

        // --- TAMBAHAN: Bagian Produk Populer ---
        rvProdukHome = view.findViewById(R.id.rvProdukHome); // Sesuai ID di XML Home

        // Memilih 6 produk secara manual
        listProdukPopuler = new ArrayList<>();
        listProdukPopuler.add(new produk("Equaltrev Black", 135000, R.drawable.baju1));
        listProdukPopuler.add(new produk("Equaltrev White", 140000, R.drawable.baju2));
        listProdukPopuler.add(new produk("Topi Impor", 100000, R.drawable.topi));
        listProdukPopuler.add(new produk("Kaos Oversize Block Black White", 150000, R.drawable.baju3));
        listProdukPopuler.add(new produk("Kaos Distro Trendy Motif Print", 210000, R.drawable.baju4));
        listProdukPopuler.add(new produk("Kaos Distro Grafiti Street", 250000, R.drawable.baju5));

        // Setup Grid 2 Kolom (Otomatis jadi 3 baris karena total 6 data)
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 2);
        rvProdukHome.setLayoutManager(gridLayoutManager);

        // Pasang Adapter Produk
        produkAdapter = new ProdukAdapter(listProdukPopuler);
        rvProdukHome.setAdapter(produkAdapter);

        // Agar scroll tetap mulus jika menggunakan NestedScrollView
        rvProdukHome.setNestedScrollingEnabled(false);

        return view;
    }

    private void autoSlide() {
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                if (currentPage == bannerList.size()) {
                    currentPage = 0;
                }
                viewPager.setCurrentItem(currentPage++, true);
                handler.postDelayed(this, 3000); // tiap 3 detik
            }
        }, 3000);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        // Menghentikan handler saat fragment hancur agar tidak terjadi memory leak
        handler.removeCallbacksAndMessages(null);
    }
}