// class turunan 4  ( pertemuan 10 polymorphism )
public class BodyScrubTreatment extends Treatment {

    // atribut khusus untuk nyimpan varian lulur
    String varianLulur;

    // untuk menginisialisasi variabel ( pertemuan 5 encapsulation ) ( constructor method )
    public BodyScrubTreatment(String namaTreatment, String kategori, double harga, String varianLulur) {
        super(namaTreatment, kategori, harga); 
        this.varianLulur = varianLulur; 
    }

    // akses public ( pertemuan 5 encapsulation )
    // menulis dan memanggil method ( Pertemuan 10 Polymorphism )
    public void info() {
        super.info();
        System.out.println("Varian Lulur   : " + varianLulur);
    }

    // akses public ( pertemuan 5 encapsulation )
    // menulis method ( Pertemuan 10 Polymorphism )
    public void caraPerawatan() {
        System.out.println("Proses         : Pemijatan lulur " + varianLulur + " ke seluruh tubuh");
    }
}