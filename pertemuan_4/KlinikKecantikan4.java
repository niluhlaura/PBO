import java.util.Scanner;

public class KlinikKecantikan4 {

    // untuk menghitung total harga kotor sebelum diskon
    public static double hitungTotalHarga(double harga, int jumlah) {
        return harga * jumlah;
    }

    // untuk menghitung besaran potongan harga
    public static double hitungPotongan(double total, double persenDiskon) {
        return total * persenDiskon;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Deklarasi tipe data dan variabel
        String namaPasien = "Ni Luh Laura";
        String namaLayanan = "";
        double hargaLayanan = 0;
        int jumlahTindakan = 1;
        double persenDiskon = 0.10; // Diskon member 10%

        // pilihan menu perawatan
        System.out.println("============ LAURACARE ============");
        System.out.println("Pilih Layanan Perawatan:");
        System.out.println("1. Facial Glowing (Rp 250.000)");
        System.out.println("2. Laser Acne Treatment (Rp 500.000)");
        System.out.println("3. Anti Aging Therapy ( Rp 750.000)");
        System.out.println("4. Chemical Peeling (Rp 350.000)");
        System.out.println("5. Skin Booster Injection (Rp 1.000.000)");
        System.out.print("Pilih nomor layanan: ");
        int pilihan = input.nextInt();

        // Control statement Switch-Case
        switch (pilihan) {
            case 1:
                namaLayanan = "Facial Glowing";
                hargaLayanan = 250000.0;
                break;
            case 2:
                namaLayanan = "Laser Acne Treatment";
                hargaLayanan = 500000.0;
                break;
            case 3:
                namaLayanan = "Anti Aging Therapy";
                hargaLayanan = 750000.0;
                break;
            case 4:
                namaLayanan = "Chemical Peeling";
                hargaLayanan = 350000.0;
                break;
            case 5:
                namaLayanan = "Skin Booster Injection";
                hargaLayanan = 1000000.0;
                break;
            default:
                System.out.println("Pilihan tidak valid!");
                return;
        }

        // Input jumlah
        System.out.print("Masukkan jumlah tindakan: ");
        jumlahTindakan = input.nextInt();

        // Kalkulasi biaya
        double totalKotor = hitungTotalHarga(hargaLayanan, jumlahTindakan);
        double jumlahDiskon = hitungPotongan(totalKotor, persenDiskon);
        double totalBayar = totalKotor - jumlahDiskon;

        // Output transaksi
        System.out.println("\n========== NOTA TRANSAKSI ==========");
        System.out.println("Klinik         : LauraCare");
        System.out.println("Nama Pasien    : " + namaPasien);
        System.out.println("Layanan        : " + namaLayanan);
        System.out.println("Harga Layanan  : Rp. " + hargaLayanan);
        System.out.println("Jumlah         : " + jumlahTindakan);
        System.out.println("------------------------------------");
        System.out.println("Total Biaya    : Rp. " + totalKotor);
        System.out.println("Potongan Diskon: Rp. " + jumlahDiskon);
        System.out.println("------------------------------------");
        System.out.printf("TOTAL BAYAR    : Rp. %.2f\n", totalBayar);
        System.out.println("====================================");
    }
}