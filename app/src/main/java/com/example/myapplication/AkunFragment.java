package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.*;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.myapplication.databinding.FragmentAkunBinding;

public class AkunFragment extends Fragment {

    private FragmentAkunBinding binding;
    private AuthViewModel authViewModel; // Tambahkan ini

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        binding = FragmentAkunBinding.inflate(inflater, container, false);

        // 1. Inisialisasi ViewModel
        authViewModel = new ViewModelProvider(this).get(AuthViewModel.class);

        // 2. Tampilkan nama secara otomatis ke TextView
        // Pastikan ID di XML adalah tvUserName (atau sesuaikan dengan ID di layout Anda)
        binding.tvUserName.setText(authViewModel.getUsernameLogin());

        // 3. Logika Logout
        binding.btnLogout.setOnClickListener(v -> {
            if(getActivity() != null){
                authViewModel.logout(); // Hapus sesi login

                Intent intent = new Intent(getActivity(), MainActivity.class);
                startActivity(intent);
                getActivity().finish();
            }
        });

        return binding.getRoot();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}