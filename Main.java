import base.Produk;

public class Main {
    public static void main(String[] args) {
        Produk p = new Produk("Indomie Goreng", "Makanan", 3500, 100);

        System.out.println(p.stok); // bisa diakses karena stok public
        // System.out.println(p.harga); // diakses via getter karena Main berada di luar package base
        // System.out.println(p.kategori); // diakses via getter karena Main berada di luar package base
        // System.out.println(p.nama); // diakses via getter karena nama private

        p.tampilkanInfo();
    }
}