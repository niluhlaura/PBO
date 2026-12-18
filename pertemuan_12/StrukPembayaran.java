// class khusus perhitungan biaya dan cetak nota pembayaran ( menu 3 )
public class StrukPembayaran {

    // untuk menghitung pajak ( pertemuan 2 Expression & Operator )
    // menyimpan pajak sementara ( pertemuan 7 memory management ) ( Call Frames - Simple Variables )
    public static double hitungPajakLayanan(double biaya) {
        if (biaya < 0) {
            throw new IllegalArgumentException("Biaya layanan ga boleh negatif!");
        }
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

    // proses hitung dan cetak nota 
    public static void cetakNotaPembayaran(PasienKlinik pasien) {

        // try catch finally, cek data kosong dan ga valid ( pertemuan 11 exception handling )
        try {
            if (pasien == null) {
                throw new NullPointerException("Data pasien belum terdaftar!");
            }
            if (pasien.getNamaKaryawan() == null || pasien.getNamaKaryawan().trim().isEmpty()) {
                throw new NullPointerException("Data therapist belum dipilih!");
            }
            if (pasien.getNamaLayanan() == null || pasien.getNamaLayanan().trim().isEmpty()) {
                throw new NullPointerException("Data layanan treatment belum dipilih!");
            }
            if (pasien.getDurasi() <= 0 || pasien.getHargaLayanan() <= 0) {
                throw new IllegalArgumentException("Harga atau durasi layanan ga valid!");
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
            System.out.printf("Total Biaya : Rp %.2f\n", kotor);
            System.out.printf("Diskon      : Rp %.2f\n", diskon);
            System.out.printf("Pajak (10%%) : Rp %.2f\n", pajak);
            System.out.printf("TOTAL BAYAR : Rp %.2f\n", bayar);
            cetakStatusStruk(str2);

        // nahan error, data kosong ( pertemuan 11 exception handling)
        } catch (NullPointerException e) {
            System.out.println("\nError (NullPointerException): " + e.getMessage());
            System.out.println("Pastikan udah registrasi & pilih layanan dulu sebelum cetak nota.");

        // nahan error, data ga valid ( pertemuan 11 exception handling )
        } catch (IllegalArgumentException e) {
            System.out.println("\nError (IllegalArgumentException): " + e.getMessage());

        // nahan error, lainnya ( pertemuan 11 exception handling )
        } catch (Exception e) {
            String namaKelas = e.getClass().getSimpleName();
            System.out.println("\nNama kelas Exception : " + namaKelas);
            System.out.println("Pesan : " + e.getMessage());
        
        // jalankan cetak nota berhasil atau gagal ( pertemuan 11 exception handling)
        } finally {
            System.out.println("[SISTEM] Proses layanan struk pembayaran selesai.\n");
        }
    }
}