// class turunan 3 ( pertemuan 10 polymorphism )
public class InfusionTreatment extends Treatment {

    // atribut khusus untuk nyimpan volume cairan
    int volumeMl;

    // untuk menginisialisasi variabel ( pertemuan 5 encapsulation ) ( constructor method )
    public InfusionTreatment(String namaTreatment, String kategori, double harga, int volumeMl) {
        super(namaTreatment, kategori, harga);
        this.volumeMl = volumeMl;
    }

    // akses public ( pertemuan 5 encapsulation )
    // menulis dan memanggil method ( Pertemuan 10 Polymorphism )
    public void info() {
        super.info();
        System.out.println("Volume Cairan  : " + volumeMl + " ml");
    }

    // akses public ( pertemuan 5 encapsulation )
    // menulis method ( Pertemuan 10 Polymorphism )
    public void caraPerawatan() {
        System.out.println("Proses         : Pemasangan infus cairan vitamin " + volumeMl + " ml untuk mencerahkan kulit");
    }
}