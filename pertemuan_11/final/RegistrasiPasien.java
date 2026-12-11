import java.util.Scanner;

// class khusus, fitur registrasi pasien ( menu 1 )
public class RegistrasiPasien {

    // akses public ( pertemuan 5 encapsulation )
    // fungsi parameter ( pertemuan 4 function & parameter )
    public static boolean jalankanRegistrasi(Scanner input, PasienKlinik pasien, Therapist[] daftarTherapist) {
        System.out.println("\nREGISTRASI PASIEN : ");
        System.out.print("Nama Pasien   : "); String nama = input.nextLine();
        System.out.print("No. Telepon   : "); String telp = input.nextLine();

        System.out.println("\nPEGAWAI THERAPIST :");
        for (int i = 0; i < daftarTherapist.length; i++) {
            System.out.print((i + 1) + ". ");
            daftarTherapist[i].tampilkanInfo(); // memanggil method class Therapist ( pertemuan 8 inheritance )
        }      
        System.out.print("Pilih nomor Therapist ( 1-4 ): ");
        int pilihTherapist = input.nextInt();
        input.nextLine();
        int index = pilihTherapist - 1;

        // percabangan if-else cek ketersediaan therapist ( pertemuan 3 Control Statement ) 
        if (index >= 0 && index < daftarTherapist.length) {
            if (daftarTherapist[index].isTersedia() == true) {
                String karyawan = daftarTherapist[index].getNama(); 
                daftarTherapist[index].setTersedia(false);    
                pasien.setDataPasien(nama, telp, karyawan); // menyimpan data pasien, therapist ke variabel privat ( pertemuan 5 encapsulation ) ( setter method )

                // mencetak alur proses registrasi ( pertemuan 7 memory management ) ( A Typical Calling Sequence )
                System.out.println("\nALUR PROSES REGISTRASI SISTEM :");
                System.out.println("\n[ MENU ] Sistem mulai mendaftarkan pasien...");
                ProsesSistem.prosesRegistrasi();
                System.out.println("[ MENU ] Pendaftaran selesai, kembali ke menu kasir");
                System.out.println("\nBerhasil dipilih dengan Therapist " + karyawan + "\n");
                return true;
            } else {
                System.out.println("Therapist ga tersedia\n");
            }
        } else {
            System.out.println("Pilihan Therapist ga tersedia\n");
        }
        return false;
    }
}