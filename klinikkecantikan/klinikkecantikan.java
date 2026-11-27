import java.util.Scanner;

// program utama
public class klinikkecantikan {

    // alur urutan kerja sistem ( pertemuan 7 memory management ) ( A Typical Calling Sequence ) 
    public static void prosesRegistrasi() {
        System.out.println("1. [ MASUK ] Mulai memproses registrasi pasien");
        System.out.println("   -> Mengecek data pasien...");
        verifikasiDataPasien();
        System.out.println("   -> Mengunci jadwal therapist...");
        konfirmasiJadwalTherapist();
        System.out.println("4. [ SELESAI ] Semua proses registrasi beres ( memori dibersihkan )");
        return;
    }
    public static void verifikasiDataPasien() {
        System.out.println("   2. [ MASUK ] Cek nama dan nomor telepon pasien");
        System.out.println("      [ SELESAI ] Data valid ( memori tugas dihapus )");
        return;
    }
    public static void konfirmasiJadwalTherapist() {
        System.out.println("   3. [ MASUK ] Kunci jadwal therapist");
        System.out.println("      [ SELESAI ] Jadwal terkunci ( memori tugas dihapus )");
        return;
    }

    // untuk menghitung pajak ( pertemuan 2 Expression & Operator )
    // menyimpan pajak sementara ( pertemuan 7 memory management ) ( Call Frames - Simple Variables )
    public static double hitungPajakLayanan(double biaya) {
        double tempPajak; 
        tempPajak = biaya * 0.10;
        return tempPajak;
    }

    // mencetak data struk pembayaran ( pertemuan 7 memory management ) ( Call Frames - Reference Variabeles )
    private static void cetakDataStruk(String s1, PasienKlinik refPasien) {
        System.out.println("Klinik      : " + s1.toString());
        refPasien.tampilkanInfo(); 
        System.out.println("Therapist   : " + refPasien.getNamaKaryawan());
        System.out.println("Layanan     : " + refPasien.getNamaLayanan());
    }

    private static void cetakStatusStruk(String s2) {
        System.out.println("Status      : " + s2.toString());
    }
    
    // cetak menu utama
    public static void tampilkanMenuUtama() {
        System.out.println("LAURACARE");
        System.out.println("1. Registrasi Pasien : ");
        System.out.println("2. Pilih Layanan Treatment : ");
        System.out.println("3. Cetak Nota Pembayaran : ");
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

        // array objek subclass Therapist ( pertemuan 8 inheritance )
        Therapist[] daftarTherapist = {
            new Therapist("Caessa", "081211110001", "Facial & Glowing", true),
            new Therapist("Misel", "081211110002", "Laser & Acne", true),
            new Therapist("Ale", "081211110003", "Whitening & Infusion", true),
            new Therapist("Momon", "081211110004", "Body Spa & Scrub", true)
        };

        // perulangan do-while ( pertemuan 3 Control Statement )
        do {
            tampilkanMenuUtama();
            pilihan = input.nextInt();
            input.nextLine();

            // switch-case ( pertemuan 3 Control Statement )
            switch (pilihan) {

                case 1:
                    System.out.println("\nREGISTRASI PASIEN : ");
                    System.out.print("Nama Pasien   : "); String nama = input.nextLine();
                    System.out.print("No. Telepon   : "); String telp = input.nextLine();

                    System.out.println("\nPEGAWAI THERAPIST :");
                    for (int i = 0; i < daftarTherapist.length; i++) {
                        System.out.print((i + 1) + ". ");
                        daftarTherapist[i].tampilkanInfo(); 
                    }      
                    System.out.print("Pilih nomor Therapist ( 1-4 ): ");
                    int pilihTherapist = input.nextInt();
                    input.nextLine();
                    int index = pilihTherapist - 1;
                    if (index >= 0 && index < daftarTherapist.length) {
                        if (daftarTherapist[index].isTersedia() == true) {
                            String karyawan = daftarTherapist[index].getNama(); 
                            daftarTherapist[index].setTersedia(false);    
                            pasien.setDataPasien(nama, telp, karyawan);
                            isRegistered = true;

                            // mencetak alur proses registrasi ( pertemuan 7 memory management ) ( A Typical Calling Sequence )
                            System.out.println("\nALUR PROSES REGISTRASI SISTEM :");
                            System.out.println("\n[ MENU ] Sistem mulai mendaftarkan pasien...");
                            prosesRegistrasi();
                            System.out.println("[ MENU ] Pendaftaran selesai, kembali ke menu kasir");
                            System.out.println("\nBerhasil dipilih dengan Therapist " + karyawan + "\n");
                        } else {
                            System.out.println("Therapist ga tersedia\n");
                        }
                    } else {
                        System.out.println("Pilihan Therapist ga tersedia\n");
                    }
                    break;

                case 2:
                    if (!isRegistered) {
                        System.out.println("\nLakukan registrasi pasien dulu\n");
                        break;
                    }
                    System.out.println("\nPILIH TREATMENT : ");
                    System.out.println("1. Facial Glowing (Rp.100.000/jam)");
                    System.out.println("2. Laser Acne Treatment (Rp.250.000/jam)");
                    System.out.println("3. Whitening infusion (Rp.500.000/jam)");
                    System.out.println("4. Body Scrub (Rp.150.000/jam)");
                    System.out.print("Pilih nomor treatment ( 1-4 ) : ");

                    int pilihTreatment = input.nextInt();
                    String layanan = "";
                    double harga = 0;

                    switch (pilihTreatment) {
                        case 1: layanan = "Facial Glowing"; harga = 100000.0; break;
                        case 2: layanan = "Laser Acne Treatment"; harga = 250000.0; break;
                        case 3: layanan = "Whitening infusion"; harga = 500000.0; break;
                        case 4: layanan = "Body Scrub"; harga = 150000.0; break;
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
                        System.out.println("\nData ga lengkap ( Pilih menu 1 & 2 terlebih dahulu )\n");
                        break;
                    }  

                    double kotor = pasien.getTotalKotor();
                    double diskon = kotor * pasien.getPersenDiskon();
                    double setelahDiskon = kotor - diskon;

                    // mencetak pajak ( pertemuan 7 memory management ) ( Call Frames - Simple Variables )
                    double pajak = hitungPajakLayanan(setelahDiskon);
                    double bayar = setelahDiskon + pajak;

                    // mencetak data struk pembayaran ( pertemuan 7 memory management ) ( Call Frames - Reference Variables )
                    String str1 = new String("LAURACARE BEAUTY CLINIC");
                    String str2 = new String("LUNAS");

                    // membuat struk pembayaran
                    System.out.println("\nSTRUCK PEMBAYARAN : ");
                    cetakDataStruk(str1, pasien);
                    System.out.println("Harga/Jam   : Rp " + pasien.getHargaLayanan());
                    System.out.println("Durasi      : " + pasien.getDurasi() + " Jam");
                    System.out.printf("Total Biaya  : Rp %.2f\n", kotor);
                    System.out.printf("Diskon       : Rp %.2f\n", diskon);
                    System.out.printf("Pajak (10%%) : Rp %.2f\n", pajak);
                    System.out.printf("TOTAL BAYAR  : Rp %.2f\n", bayar);
                    cetakStatusStruk(str2);
                    System.out.println();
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