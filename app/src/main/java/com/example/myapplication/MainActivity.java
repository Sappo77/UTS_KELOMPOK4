package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.myapplication.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    AuthViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        viewModel = new ViewModelProvider(this).get(AuthViewModel.class);

        binding.btnLogin.setOnClickListener(v -> {
            String user = binding.etUsername.getText().toString();
            String pass = binding.etPassword.getText().toString();

            if(user.isEmpty()){
                binding.etUsername.setError("Username wajib diisi");
                return;
            }

            if(pass.isEmpty()){
                binding.etPassword.setError("Password wajib diisi");
                return;
            }

            viewModel.login(user, pass);
        });

        viewModel.loginResult.observe(this, result -> {
            if(result){
                startActivity(new Intent(this, HomeActivity.class));
                finish();
            } else {
                Toast.makeText(this, "Login Gagal", Toast.LENGTH_SHORT).show();
            }
        });

        binding.btnRegister.setOnClickListener(v -> {
            startActivity(new Intent(this, RegisterActivity.class));
        });

        if(viewModel.message != null){
            viewModel.message.observe(this, msg -> {
                Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
            });
        }
    }
}