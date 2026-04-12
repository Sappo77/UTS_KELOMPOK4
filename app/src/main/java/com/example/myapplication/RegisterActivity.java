package com.example.myapplication;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.myapplication.databinding.ActivityRegisterBinding;

public class RegisterActivity extends AppCompatActivity {

    private ActivityRegisterBinding binding;
    AuthViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityRegisterBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        viewModel = new ViewModelProvider(this).get(AuthViewModel.class);

        binding.btnReg.setOnClickListener(v -> {
            String user = binding.etUser.getText().toString();
            String pass = binding.etPass.getText().toString();

            if(user.isEmpty()){
                binding.etUser.setError("Username wajib diisi");
                return;
            }

            if(pass.isEmpty()){
                binding.etPass.setError("Password wajib diisi");
                return;
            }

            if(pass.length() < 6){
                binding.etPass.setError("Password minimal 6 karakter");
                return;
            }

            viewModel.register(user, pass);
        });

        viewModel.registerResult.observe(this, result -> {
            if(result){
                Toast.makeText(this, "Berhasil Register", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Gagal Register", Toast.LENGTH_SHORT).show();
            }
        });

        if(viewModel.message != null){
            viewModel.message.observe(this, msg -> {
                Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
            });
        }
    }
}