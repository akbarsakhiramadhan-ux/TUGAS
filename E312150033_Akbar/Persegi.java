package E312150033_Akbar; // nama packagenya

public class Persegi extends BangunDatar { // nama class turunannya

    // method private beratribut sisi dengan tipe data double
    private double sisi;

    // method public bernama Persegi memiliki parameter sisi dengan tipe data double
    public Persegi(double sisi) {
        this.sisi = sisi; //inisialisasi nilai sisi
    }

    @Override // method yang terjadi antara class induk dan class turunannya
    public double luas() { // method bersifat publik dengan tipe data double
        // mengembalikan nilai hasil dari sisi dikali sisi
        return sisi * sisi; // rumus luas persegi yaitu sisi x sisi
    }

    @Override
    public double keliling() {
        // mengembalikan nilai hasil dari 4 dikali sisi
        return 4 * sisi; // rumus keliling persegi yaitu 4 x sisi
    }
}