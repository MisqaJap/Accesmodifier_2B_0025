import javax.sound.midi.Soundbank;

import base.Produk;

public class Main {
    public static void main(String[] args) {
        Produk p = new Produk("Indomie Goreng", 3500, 100);
        System.out.println(p.getHarga());
        System.out.println(p.getNama());
        System.out.println(p.getStok());
        p.setHarga(10000.0);
        p.setStok(150);
        System.out.println("Nama : " + p.getNama() + " Harga : " + p.getHarga() + " Stok : " + p.getStok());
    }
}