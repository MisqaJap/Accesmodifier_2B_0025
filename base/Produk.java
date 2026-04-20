package base;

public class Produk {
    // atribut
    private String nama;
    String kategori;
    protected double harga;
    public int stok;
    
//constructor
public Produk(String nama, String kategori, double harga, int stok) {
    this.nama = nama;
    this.kategori = kategori;
    this.harga = harga;
    this.stok = stok;
}


public void tampilkanInfo(){
    System.out.println("Produk: " + nama);
    System.out.println("Kategori: " + kategori);
    System.out.println("Harga: " + harga);
    System.out.println("Stok: " + stok);
    System.out.println("-------------------------");
}

}