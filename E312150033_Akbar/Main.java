package E312150033_Akbar; // nama packagenya

public class Main { // nama class utama
    // method utama dengan tipe data void
    public static void main(String[] args) {

        // membuat objek dari anak class dengan parameter yang sesuai
        Persegi persegi = new Persegi(4);
        Lingkaran lingkaran = new Lingkaran(7);
        Segitiga segitiga = new Segitiga(6, 8);

        // menampilkan hasil luas dan keliling persegi
        System.out.println("Persegi:");
        System.out.println("Luas: " + persegi.luas());
        System.out.println("Keliling: " + persegi.keliling());

        // menampilkan hasil luas dan keliling lingkaran
        System.out.println("\nLingkaran:");
        System.out.println("Luas: " + lingkaran.luas());
        System.out.println("Keliling: " + lingkaran.keliling());

        // menampilkan hasil luas dan keliling segitiga
        System.out.println("\nSegitiga:");
        System.out.println("Luas: " + segitiga.luas());
        System.out.println("Keliling: " + segitiga.keliling());
    }
}