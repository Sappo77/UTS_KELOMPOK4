package com.example.myapplication;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;

public class AuthViewModel extends AndroidViewModel {

    private DatabaseHelper db;
    // Tambahkan variabel SharedPreferences
    private SharedPreferences sharedPreferences;

    public MutableLiveData<Boolean> loginResult = new MutableLiveData<>();
    public MutableLiveData<Boolean> registerResult = new MutableLiveData<>();
    public MutableLiveData<String> message = new MutableLiveData<>();

    public AuthViewModel(@NonNull Application application) {
        super(application);
        db = new DatabaseHelper(application.getApplicationContext());
        // Inisialisasi SharedPreferences di constructor
        sharedPreferences = application.getSharedPreferences("SesiUser", Context.MODE_PRIVATE);
    }

    public void login(String username, String password) {

        if(TextUtils.isEmpty(username)){
            message.setValue("Username tidak boleh kosong");
            return;
        }

        if(TextUtils.isEmpty(password)){
            message.setValue("Password tidak boleh kosong");
            return;
        }

        boolean result = db.login(username, password);
        loginResult.setValue(result);

        if(!result){
            message.setValue("Login gagal");
        } else {
            // TAMBAHAN: Simpan username ke sesi jika login berhasil
            sharedPreferences.edit().putString("username_login", username).apply();
        }
    }

    // 📝 REGISTER
    public void register(String username, String password) {

        if(TextUtils.isEmpty(username)){
            message.setValue("Username tidak boleh kosong");
            return;
        }

        if(TextUtils.isEmpty(password)){
            message.setValue("Password tidak boleh kosong");
            return;
        }

        if(password.length() < 6){
            message.setValue("Password minimal 6 karakter");
            return;
        }

        boolean result = db.register(username, password);
        registerResult.setValue(result);

        if(result){
            message.setValue("Register berhasil");
        } else {
            message.setValue("Register gagal");
        }
    }

    // --- TAMBAHAN METODE BARU DI BAWAH INI ---

    public String getUsernameLogin() {
        // Mengambil nama yang tersimpan, jika kosong kembalikan "Pengguna"
        return sharedPreferences.getString("username_login", "Pengguna");
    }

    public void logout() {
        // Menghapus data sesi saat logout
        sharedPreferences.edit().clear().apply();
    }
}