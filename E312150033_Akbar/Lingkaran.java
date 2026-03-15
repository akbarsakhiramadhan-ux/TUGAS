package E312150033_Akbar; // nama packagenya

public class Lingkaran extends BangunDatar { // nama class turunannya

    int r; // atribut jari-jari bertipe data integer

    // method public bernama Lingkaran memiliki parameter r dengan tipe data integer
    public Lingkaran(int r) {
        this.r = r; //inisialisasi nilai r
    }

    // method bersifat publik dengan tipe data double
    public double luas() {
        // mengembalikan nilai hasil dari pi dikali jari-jari kuadrat
        return Math.PI * r * r; // rumus luas lingkaran yaitu pi x r x r
    }

    public double keliling() {
        // mengembalikan nilai hasil dari 2 dikali pi dikali jari-jari
        return 2 * Math.PI * r; // rumus keliling lingkaran yaitu 2 x pi x r
    }
}