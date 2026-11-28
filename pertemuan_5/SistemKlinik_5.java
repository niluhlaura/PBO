import java.util.Scanner;

public class SistemKlinik_5 {

    // tampilkan menu utama ( pertemuan 4 Function & Parameter )
    public static void tampilkanMenuUtama() {
        System.out.println("LAURACARE");
        System.out.println("1. Registrasi Pasien");
        System.out.println("2. Pilih Layanan Treatment");
        System.out.println("3. Cetak Nota Pembayaran");
        System.out.println("4. Keluar");
        System.out.print("Pilih Menu ( 1-4 ) : ");
    }

    // operasi aritmatika ( pertemuan 2 Expression & Operator )
    public static double hitungTotalHarga(double hargaPerJam, int durasiJam) {
        return hargaPerJam * durasiJam;
    }

    // diskon bertingkat ( pertemuan 3 Control Statement )
    public static double hitungPersenDiskon(double totalKotor) {
        if (totalKotor >= 400000) {
            return 0.15;
        } else if (totalKotor >= 200000) {
            return 0.10;
        } else {
            return 0.05;
        }
    }

    // tampilan nota pembayaran ( pertemuan 4 Function & Parameter )
    public static void cetakNota(
        String namaPasien,
        String telp,
        String therapist,
        String layanan,
        double harga,
        int durasiJam,
        double totalKotor,
        double persenDiskon
    ) {
        double jumlahDiskon = totalKotor * persenDiskon;
        double totalBayar = totalKotor - jumlahDiskon;
        int durasiMenit = durasiJam * 60;

        System.out.println("\nSTRUK PEMBAYARAN");
        System.out.println("Nama Pasien  : " + namaPasien);
        System.out.println("No. Telepon  : " + telp);
        System.out.println("Therapist    : " + therapist);
        System.out.println("Layanan      : " + layanan);
        System.out.println("Harga/Jam    : Rp " + harga);
        System.out.println("Durasi       : " + durasiJam + " Jam (" + durasiMenit + " Menit)");
        System.out.println("Total Biaya  : Rp " + totalKotor);
        System.out.println("Diskon (" + (int)(persenDiskon * 100) + "%) : -Rp " + jumlahDiskon);
        System.out.printf("TOTAL BAYAR  : Rp %.2f\n", totalBayar);
    }

    // deklarasi variabel dan tipe data ( pertemuan 2 Expression & Operator )
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String namaPasien = "", noTelepon = "", namaKaryawan = "", namaLayanan = "";
        double hargaLayanan = 0;
        int durasiJam = 1, pilihan;
        boolean isRegistered = false, isTreatmentSelected = false;

        // perulangan do-while ( pertemuan 3 Control Statement )
        do {
            tampilkanMenuUtama();
            pilihan = input.nextInt();
            input.nextLine();

            // switch-case ( pertemuan 3 Control Statement )
            switch (pilihan) {
                case 1:
                    System.out.println("\nREGISTRASI PASIEN");
                    System.out.print("Nama Pasien    : "); namaPasien = input.nextLine();
                    System.out.print("No. Telepon    : "); noTelepon = input.nextLine();
                    System.out.print("Nama Therapist : "); namaKaryawan = input.nextLine();
                    isRegistered = true;
                    System.out.println("Pasien berhasil daftar\n");
                    break;

                case 2:
                    if (!isRegistered) {
                        System.out.println("\nlakukan registrasi pasien dulu");
                        break;
                    }
                    System.out.println("\nPILIH TREATMENT");
                    System.out.println("1. Facial Glowing (Rp.250.000/jam)");
                    System.out.println("2. Laser Acne Treatment (Rp.500.000/jam)");
                    System.out.print("Pilih nomor treatment ( 1-2 ) : ");
                    int pilihTreatment = input.nextInt();

                    switch (pilihTreatment) {
                        case 1: namaLayanan = "Facial Glowing"; hargaLayanan = 250000.0; break;
                        case 2: namaLayanan = "Laser Acne Treatment"; hargaLayanan = 500000.0; break;
                        default: System.out.println("Pilih treatment error."); continue;
                    }

                    System.out.print("Masukkan Durasi Treatment ( Jam ) : ");
                    durasiJam = input.nextInt();

                    isTreatmentSelected = true;
                    System.out.println("Treatment berhasil dipilih\n");
                    break;

                case 3:
                    if (!isRegistered || !isTreatmentSelected) {
                        System.out.println("\nData belum lengkap");
                        break;
                    }
                    double totalKotor = hitungTotalHarga(hargaLayanan, durasiJam);
                    double persenDiskon = hitungPersenDiskon(totalKotor);

                    cetakNota(
                        namaPasien,
                        noTelepon,
                        namaKaryawan,
                        namaLayanan,
                        hargaLayanan,
                        durasiJam,
                        totalKotor,
                        persenDiskon
                    );

                case 4:
                    System.out.println("\nTerima kasih\n");
                    break;

                default:
                    System.out.println("\nPilihan menu error, pilih menu 1-4");
            }
        } while (pilihan != 4);
    }
}