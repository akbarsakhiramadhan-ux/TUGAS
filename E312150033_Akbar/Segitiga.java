package E312150033_Akbar; // nama packagenya

public class Segitiga extends BangunDatar { // nama class turunannya
    
    int alas; // atribut alas bertipe data integer
    int tinggi; // atribut tinggi bertipe data integer

    // method public bernama Segitiga memiliki parameter alas dan tinggi bertipe data integer
    public Segitiga(int alas, int tinggi) {
        this.alas = alas; // inisialisasi nilai alas
        this.tinggi = tinggi; // inisialisasi nilai tinggi
    }

    // method bersifat publik dengan tipe data double
    public double luas() {
        // mengembalikan nilai hasil dari 0.5 dikali alas dikali tinggi
        return 0.5 * alas * tinggi; //rumus luas segitiga yaitu 1/2 x alas x tinggi
    }

    public double keliling() {
        // mengembalikan nilai hasil dari jumlah ketiga sisi segitiga
        return alas + tinggi + Math.sqrt(alas * alas + tinggi * tinggi); // rumus keliling segitiga
    }
}