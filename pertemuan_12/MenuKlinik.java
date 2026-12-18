// class khusus, tampilan menu klinik
public class MenuKlinik {

    // cetak menu utama
    public static void tampilkanMenuUtama() {
        System.out.println("LAURACARE");
        System.out.println("1. Registrasi Pasien : ");
        System.out.println("2. Pilih Layanan Treatment : ");
        System.out.println("3. Info Detail Treatment : ");
        System.out.println("4. Cetak Nota Pembayaran : ");
        System.out.println("5. Keluar");
        System.out.print("Pilih Menu ( 1-5 ) : ");
    }

    // cetak daftar treatment
    public static void tampilkanDaftarTreatment() {
        System.out.println("\nPILIH TREATMENT : ");
        System.out.println("1. Facial Glowing (Rp.100.000/jam)");
        System.out.println("2. Laser Acne Treatment (Rp.250.000/jam)");
        System.out.println("3. Whitening infusion (Rp.500.000/jam)");
        System.out.println("4. Body Scrub (Rp.150.000/jam)");
        System.out.print("Pilih nomor treatment ( 1-4 ) : ");
    }
}