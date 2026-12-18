// class khusus, alur kerja sistem ( pertemuan 7 memory management )
public class ProsesSistem {

    // akses public ( pertemuan 5 encapsulation )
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

    // akses public ( pertemuan 5 encapsulation )
    // sub proses 1, mengecek kelengkapan data pasien ( pertemuan 4 function & parameter )
    public static void verifikasiDataPasien() {
        System.out.println("   2. [ MASUK ] Cek nama dan nomor telepon pasien");
        System.out.println("      [ SELESAI ] Data valid ( memori tugas dihapus )");
        return;
    }

    // akses public ( pertemuan 5 encapsulation )
    // sub proses 2, mengunci jadwal therapist ( pertemuan 4 function & parameter )
    public static void konfirmasiJadwalTherapist() {
        System.out.println("   3. [ MASUK ] Kunci jadwal therapist");
        System.out.println("      [ SELESAI ] Jadwal terkunci ( memori tugas dihapus )");
        return;
    }
}