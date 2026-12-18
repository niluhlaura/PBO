import java.util.InputMismatchException;
import java.util.Scanner;

// class khusus, fitur registrasi pasien ( menu 1 )
public class RegistrasiPasien {

    // akses public ( pertemuan 5 encapsulation )
    // fungsi parameter ( pertemuan 4 function & parameter )
    // melempar error ke main ( pertemuan 11 exception handling )
    public static boolean jalankanRegistrasi(Scanner input, PasienKlinik pasien, Therapist[] daftarTherapist) throws Exception {
        System.out.println("\nREGISTRASI PASIEN : ");

        String nama;
        String telp;

        // ulang input nama ( pertemuan 11 exception handling )
        while (true) {
            try {
                System.out.print("Nama Pasien   : ");
                nama = input.nextLine().trim();
                if (nama.isEmpty()) {
                    throw new Exception("Nama pasien ga boleh kosong!");
                }
                break;
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage() + "\n");
            }
        }

        // ulang input no.telepon ( pertemuan 11 exception handling )
        while (true) {
            try {
                System.out.print("No. Telepon   : ");
                telp = input.nextLine().trim();
                if (telp.isEmpty()) {
                    throw new Exception("No. telepon ga boleh kosong!");
                }
                long cekAngka = Long.parseLong(telp);
                if (cekAngka < 0) {
                    throw new Exception("No. telepon ga boleh negatif!");
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("Error: No. telepon harus berupa angka!\n");
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage() + "\n");
            }
        }

        // menampilkan daftar therapist ( pertemuan 8 inheritance )
        System.out.println("\nPEGAWAI THERAPIST :");
        for (int i = 0; i < daftarTherapist.length; i++) {
            System.out.print((i + 1) + ". ");
            daftarTherapist[i].tampilkanInfo(); 
        }

        int index = 0;
        // pengulangan pilih therapist ( pertemuan 11 exception handling )
        while (true) {
            try {
                System.out.print("Pilih nomor Therapist ( 1-" + daftarTherapist.length + " ): ");
                int pilihTherapist = input.nextInt();
                input.nextLine();
                index = pilihTherapist - 1;

                // cek batas index 
                Therapist dipilih = daftarTherapist[index];

                // percabangan if-else cek ketersediaan therapist ( pertemuan 3 Control Statement )
                if (dipilih.isTersedia() == true) {
                    String karyawan = dipilih.getNama();
                    dipilih.setTersedia(false); 

                    // mencetak alur proses registrasi ( pertemuan 7 memory management ) ( A Typical Calling Sequence )
                    System.out.println("\nALUR PROSES REGISTRASI SISTEM :");
                    System.out.println("\n[ MENU ] Sistem mulai mendaftarkan pasien...");
                    ProsesSistem.prosesRegistrasi();
                    System.out.println("[ MENU ] Pendaftaran selesai, kembali ke menu kasir");
                    System.out.println("\nBerhasil dipilih dengan Therapist " + karyawan + "\n");
                    return true;
                } else {
                    // melempar error ( pertemuan 11 exception handling )
                    throw new Exception("Therapist " + dipilih.getNama() + " ga tersedia");
                }

            // nahan error, salah input ( pertemuan 11 exception handling )
            } catch (InputMismatchException e) {
                System.out.println("Error: Pilihan therapist harus berupa angka!\n");
                input.nextLine();

            // nahan error, index diluar batas array ( pertemuan 11 exception handling )
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Error: Pilihan nomor therapist di luar daftar (1-" + daftarTherapist.length + ")!\n");

            // nahan error, data ga valid ( pertemuan 11 exception handling )
            } catch (Exception e) {
                
                // lempar ulang ke main ( pertemuan 11 exception handling )
                throw e;
            }
        }
    }
}