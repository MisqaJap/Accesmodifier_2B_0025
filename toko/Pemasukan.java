package toko;

import base.Produk;

class Pemasukan extends Produk {
    private double totalPemasukan;

    public Pemasukan(String nama, double harga, int stok, String kategori) {
        super(nama, kategori, harga, stok);
        this.totalPemasukan = 0;
    }
}