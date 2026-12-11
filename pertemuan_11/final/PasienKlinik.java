// class turunan 2, subclass ( pertemuan 8 inheritance ) ( Hierarchical Inheritance )
public class PasienKlinik extends Person {

    // akses privat ( pertemuan 5 encapsulation )
    // deklarasi variabel dan tipe data ( pertemuan 2 Expression & Operator )
    private String namaKaryawan;
    private String namaLayanan;
    private double hargaLayanan;
    private int durasiJam;

    // untuk menginisialisasi variabel ( pertemuan 5 encapsulation ) ( constructor method )
    public PasienKlinik() {
        super(); 
        this.namaLayanan = "-";
        this.hargaLayanan = 0.0;
        this.durasiJam = 0;
    }

    // fungsi parameter ( pertemuan 4 function & parameter )
    // untuk variabel privat ( pertemuan 5 encapsulation ) ( setter method )
    public void setDataPasien(String nama, String telp, String karyawan) {
        setDataPerson(nama, telp); 
        this.namaKaryawan = karyawan;
    }

    // fungsi parameter ( pertemuan 4 function & parameter )
    // untuk mengisi variabel privat data treatment ( pertemuan 5 encapsulation ) ( setter method )
    public void setTreatment(String layanan, double harga, int durasi) {
        this.namaLayanan = layanan;
        this.hargaLayanan = harga;
        this.durasiJam = durasi;
    }

    // untuk ngebaca data dari variabel privat ( pertemuan 5 encapsulation ) ( getter method )
    public String getNamaPasien() {
        return getNama(); 
    }
    public String getNamaKaryawan() {
        return this.namaKaryawan;
    }
    public String getNamaLayanan() {
        return this.namaLayanan;
    }
    public double getHargaLayanan() {
        return this.hargaLayanan;
    }
    public int getDurasi() {
        return this.durasiJam;
    }

    // method overriding ( pertemuan 8 inheritance )
    @Override
    public void tampilkanInfo() {
        System.out.println("Nama Pasien : " + getNama());
        System.out.println("No. Telepon : " + getNoTelepon());
    }

    // untuk menghitung total harga dan diskon ( pertemuan 2 Expression & Operator )
    // logika percabangan ( pertemuan 3 Control Statement )
    public double getTotalKotor() {
        return this.hargaLayanan * this.durasiJam;
    }
    public double getPersenDiskon() {
        double total = getTotalKotor();
        if (total >= 400000) return 0.15;
        else if (total >= 200000) return 0.10;
        else return 0.05;
    }
}