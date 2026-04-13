package com.example.myapplication;

public class Produk {

//    Atribut
    private String nama;
    private int harga;
    private int gambar;


//    Constructor
    public Produk(String nama, int harga, int gambar) {
        this.nama = nama;
        this.harga = harga;
        this.gambar = gambar;
    }

    public String getNama() {
        return nama;
    }

    public int getHarga() {
        return harga;
    }

    public int getGambar() {
        return gambar;
    }
}