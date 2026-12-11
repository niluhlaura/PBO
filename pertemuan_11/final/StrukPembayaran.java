// class khusus perhitungan biaya dan cetak nota pembayaran ( menu 3 )
public class StrukPembayaran {

    // untuk menghitung pajak ( pertemuan 2 Expression & Operator )
    // menyimpan pajak sementara ( pertemuan 7 memory management ) ( Call Frames - Simple Variables )
    public static double hitungPajakLayanan(double biaya) {
        double tempPajak; 
        tempPajak = biaya * 0.10;
        return tempPajak;
    }

    // mencetak data struk pembayaran ( pertemuan 7 memory management ) ( Call Frames - Reference Variables )
    private static void cetakDataStruk(String s1, PasienKlinik refPasien) {
        System.out.println("Klinik      : " + s1.toString());
        refPasien.tampilkanInfo(); 
        System.out.println("Therapist   : " + refPasien.getNamaKaryawan());
        System.out.println("Layanan     : " + refPasien.getNamaLayanan());
    }

    // mencetak status struk pembayaran ( pertemuan 7 memory management ) ( Call Frames - Reference Variables )
    private static void cetakStatusStruk(String s2) {
        System.out.println("Status      : " + s2.toString());
    }

    // proses hitung total dan cetak nota lengkap
    public static void cetakNotaPembayaran(PasienKlinik pasien) {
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
        System.out.printf("Total Biaya : Rp %.2f\n", kotor);
        System.out.printf("Diskon      : Rp %.2f\n", diskon);
        System.out.printf("Pajak (10%%) : Rp %.2f\n", pajak);
        System.out.printf("TOTAL BAYAR : Rp %.2f\n", bayar);
        cetakStatusStruk(str2);
        System.out.println();
    }
}