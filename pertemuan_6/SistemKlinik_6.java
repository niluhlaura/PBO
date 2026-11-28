import java.util.Scanner;

// untuk menyimpan variabel dan method ( pertemuan 5 encapsulation)
class PasienKlinik {

    // akses privat ( pertemuan 5 encapsulation)
    // deklarasi variabel dan tipe data ( pertemuan 2 Expression & Operator )
    private String namaPasien;
    private String noTelepon;
    private String namaKaryawan;
    private String namaLayanan;
    private double hargaLayanan;
    private int durasiJam;

    // untuk menginisialisasi variabel ( pertemuan 5 encapsulation ) ( constructor method )
    public PasienKlinik() {
        this.namaPasien = "-";
        this.namaLayanan = "-";
        this.hargaLayanan = 0.0;
        this.durasiJam = 0;
    }

    // fungsi parameter ( pertemuan 4 function & parameter )
    // untuk variabel privat ( pertemuan 5 encapsulation ) ( setter method )
    public void setDataPasien(String nama, String telp, String karyawan) {
        this.namaPasien = nama;
        this.noTelepon = telp;
        this.namaKaryawan = karyawan;
    }
    public void setTreatment(String layanan, double harga, int durasi) {
        this.namaLayanan = layanan;
        this.hargaLayanan = harga;
        this.durasiJam = durasi;
    }

    // untuk membaca data dari variabel privat ( pertemuan 5 encapsulation ) (getter method )
    public String getNamaPasien() { return this.namaPasien; }
    public String getNoTelepon() { return this.noTelepon; }
    public String getNamaKaryawan() { return this.namaKaryawan; }
    public String getNamaLayanan() { return this.namaLayanan; }
    public double getHargaLayanan() { return this.hargaLayanan; }
    public int getDurasi() { return this.durasiJam; }

    // untuk menghitung total harga dan diskon ( pertemuan 2 Expression & Operator )
    // logika percabgangan ( pertemuan 3 Control Statement )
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

// program utama
public class SistemKlinik_6 {

    // cetak menu utama
    public static void tampilkanMenuUtama() {
        System.out.println("LAURACARE");
        System.out.println("1. Registrasi Pasien: ");
        System.out.println("2. Pilih Layanan Treatment: ");
        System.out.println("3. Cetak Nota Pembayaran: ");
        System.out.println("4. Keluar");
        System.out.print("Pilih Menu ( 1-4 ) : ");
    }

    // deklarasi variabel dan tipe data ( pertemuan 2 Expression & Operator )
    // untuk membuat objek baru dari class ( pertemuan 5 encapsulation )
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        PasienKlinik pasien = new PasienKlinik();
        int pilihan;
        boolean isRegistered = false, isTreatmentSelected = false;

        // perulangan do-while ( pertemuan 3 Control Statement )
        do {
            tampilkanMenuUtama();
            pilihan = input.nextInt();
            input.nextLine();

            // switch-case ( pertemuan 3 Control Statement )
            switch (pilihan) {
                case 1:
                    System.out.println("\nREGISTRASI PASIEN : ");
                    System.out.print("Nama Pasien    : "); String nama = input.nextLine();
                    System.out.print("No. Telepon    : "); String telp = input.nextLine();
                    System.out.print("Nama Therapist : "); String karyawan = input.nextLine();
                    pasien.setDataPasien(nama, telp, karyawan);
                    isRegistered = true;
                    System.out.println("Pasien berhasil daftar\n");
                    break;

                case 2:
                    if (!isRegistered) {
                        System.out.println("\nLakukan registrasi pasien dulu\n");
                        break;
                    }
                    System.out.println("\nPILIH TREATMENT: ");
                    System.out.println("1. Facial Glowing (Rp.100.000/jam)");
                    System.out.println("2. Laser Acne Treatment (Rp.500.000/jam)");
                    System.out.println("3. Whitening infusion (Rp.250.000/jam)");
                    System.out.print("Pilih nomor treatment ( 1-3 ) : ");
                    int pilihTreatment = input.nextInt();
                    String layanan = "";
                    double harga = 0;

                    switch (pilihTreatment) {
                        case 1: layanan = "Facial Glowing"; harga = 100000.0; break;
                        case 2: layanan = "Laser Acne Treatment"; harga = 500000.0; break;
                        case 3: layanan = "Whitening infusion"; harga = 250000.0; break;
                        default: System.out.println("Pilihan error.\n"); continue;
                    }
                    System.out.print("Masukkan Durasi Treatment ( Jam ) : ");
                    int durasi = input.nextInt();
                    pasien.setTreatment(layanan, harga, durasi);
                    isTreatmentSelected = true;
                    System.out.println("Treatment berhasil dipilih\n");
                    break;

                case 3:
                    if (!isRegistered || !isTreatmentSelected) {
                        System.out.println("\nData belum lengkap (Pilih menu 1 & 2 terlebih dahulu)\n");
                        break;
                    }
                    double kotor = pasien.getTotalKotor();
                    double diskon = kotor * pasien.getPersenDiskon();
                    double bayar = kotor - diskon;

                    // membuat struk pembayaran
                    System.out.println("\nSTRUCK PEMBAYARAN : ");
                    System.out.println("Nama Pasien : " + pasien.getNamaPasien());
                    System.out.println("No. Telepon : " + pasien.getNoTelepon());
                    System.out.println("Therapist   : " + pasien.getNamaKaryawan());
                    System.out.println("Layanan     : " + pasien.getNamaLayanan());
                    System.out.println("Harga/Jam   : Rp " + pasien.getHargaLayanan());
                    System.out.println("Durasi      : " + pasien.getDurasi() + " Jam");
                    System.out.println("Total Biaya : Rp " + kotor);
                    System.out.println("Diskon      : Rp " + diskon);
                    System.out.printf("TOTAL BAYAR : Rp %.2f\n\n", bayar);
                    break;

                case 4:
                    System.out.println("\nTerima kasih\n");
                    break;
                default:
                    System.out.println("\nPilihan menu error, pilih menu 1-4\n");
            }
        } while (pilihan != 4);
        input.close();
    }
}