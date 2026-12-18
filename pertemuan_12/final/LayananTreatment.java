import java.util.InputMismatchException;
import java.util.Scanner;

// class khusus, fitur layanan treatment ( menu 2 )
public class LayananTreatment {

    // akses public ( pertemuan 5 encapsulation )
    // throws Exception untuk melempar error ke main() ( pertemuan 11 exception handling )
    public static boolean pilihLayanan(Scanner input, PasienKlinik pasien) throws Exception {
        int pilihTreatment = 0;
        String layanan = "";
        double harga = 0;

        // pengulangan jika salah input pilihan treatment ( pertemuan 11 exception handling )
        while (true) {
            try {
                // memanggil method dari class MenuKlinik
                MenuKlinik.tampilkanDaftarTreatment();

                // deklarasi variabel dan tipe data ( pertemuan 2 Expression & Operator )
                pilihTreatment = input.nextInt();
                input.nextLine(); // bersihin sisa Enter di buffer

                // switch-case untuk menentukan nama dan harga layanan ( pertemuan 3 Control Statement )
                switch (pilihTreatment) {
                    case 1: layanan = "Facial Glowing"; harga = 100000.0; break;
                    case 2: layanan = "Laser Acne Treatment"; harga = 250000.0; break;
                    case 3: layanan = "Whitening infusion"; harga = 500000.0; break;
                    case 4: layanan = "Body Scrub"; harga = 150000.0; break;
                    default:
                        throw new IllegalArgumentException("Pilihan layanan ga tersedia (harus 1-4)!");
                }
                break; // keluar dari while kalau pilihan udah valid
            } catch (InputMismatchException e) {
                System.out.println("Error: Pilihan layanan harus berupa angka!\n");
                input.nextLine(); // kosongkan input yang salah
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage() + "\n");
            }
        }

        // validasi durasi jam dengan throw & throws ( pola bilpositif pertemuan 11 )
        int durasi = 0;
        try {
            System.out.print("Masukkan Durasi Treatment ( Jam ) : ");
            durasi = input.nextInt();
            input.nextLine();

            if (durasi <= 0) {
                throw new Exception("Durasi treatment harus lebih dari 0 jam!");
            }
        } catch (InputMismatchException e) {
            input.nextLine(); // kosongkan input yang salah
            throw new Exception("Durasi harus berupa angka!");
        } catch (Exception e) {
            // lempar ulang ke klinikkecantikan.java ( konsep throw e pertemuan 11 )
            throw e;
        }

        // menyimpan data ke objek ( pertemuan 5 encapsulation ) ( setter method )
        pasien.setTreatment(layanan, harga, durasi);
        System.out.println("Treatment berhasil dipilih\n");
        return true;
    }
}