// class turunan 1 ( pertemuan 10 polymorphism )
public class FacialTreatment extends Treatment {

    // atribut khusus untuk nyimpan jenis masker
    String jenisMasker;

    // untuk menginisialisasi variabel ( pertemuan 5 encapsulation ) ( constructor method )
    public FacialTreatment(String namaTreatment, String kategori, double harga, String jenisMasker) {
        super(namaTreatment, kategori, harga);
        this.jenisMasker = jenisMasker;
    }

    // akses public ( pertemuan 5 encapsulation )
    // menulis dan memanggil method ( Pertemuan 10 Polymorphism )
    public void info() {
        super.info();
        System.out.println("Jenis Masker   : " + jenisMasker);
    }

    // akses public ( pertemuan 5 encapsulation )
    // menulis method ( Pertemuan 10 Polymorphism )
    public void caraPerawatan() {
        System.out.println("Proses         : Pembersihan wajah, pembersihan komedo, dan memakai " + jenisMasker);
    }
}