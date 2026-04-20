import base.Makanan;


public class Main {
    public static void main(String[] args) {
        Makanan e = new Makanan("Gacoan", 10000.0, 1, 1);

        e.setExpired(2);
        e.tampilData();
    }
}