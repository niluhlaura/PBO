// class induk ( pertemuan 10 polymorphism )
public class Treatment {

    // deklarasi variabel, tipe data atribut umum ( pertemuan 2 Expression & Operator )
    String namaTreatment;
    String kategori;
    double harga;

    // akses public ( pertemuan 5 encapsulation )
    // menginisialisasi variabel objek dibuat ( pertemuan 5 encapsulation ) ( constructor method )
    public Treatment(String namaTreatment, String kategori, double harga) {
        this.namaTreatment = namaTreatment;
        this.kategori = kategori;
        this.harga = harga;
    }

    // akses public ( pertemuan 5 encapsulation )
    // method yg di override oleh class turunan ( pertemuan 10 polymorphism )
    public void info() {
        System.out.println("Nama Treatment : " + namaTreatment);
        System.out.println("Kategori       : " + kategori);
        System.out.println("Harga          : Rp " + harga);
    }

    // akses public ( pertemuan 5 encapsulation )
    // method yg di override oleh class turunan ( pertemuan 10 polymorphism )
    public void caraPerawatan() {
        System.out.println("Melakukan perawatan kecantikan standar klinik.");
    }
}