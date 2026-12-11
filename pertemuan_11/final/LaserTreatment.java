// class turunan 2 ( pertemuan 10 polymorphism )
public class LaserTreatment extends Treatment {

    // atribut khusus untuk nyimpan tingkat energi
    int tingkatEnergi;

    // untuk menginisialisasi variabel ( pertemuan 5 encapsulation ) ( constructor method )
    public LaserTreatment(String namaTreatment, String kategori, double harga, int tingkatEnergi) {
        super(namaTreatment, kategori, harga);
        this.tingkatEnergi = tingkatEnergi;
    }

    // akses public ( pertemuan 5 encapsulation )
    // menulis dan memanggil method ( Pertemuan 10 Polymorphism )
    public void info() {
        super.info();
        System.out.println("Tingkat Energi : Level " + tingkatEnergi);
    }

    // akses public ( pertemuan 5 encapsulation )
    // menulis method ( Pertemuan 10 Polymorphism )
    public void caraPerawatan() {
        System.out.println("Proses         : Penembakan sinar laser level " + tingkatEnergi + " untuk mengatasi bekas jerawat");
    }
}