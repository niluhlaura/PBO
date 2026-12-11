import java.util.Scanner;

// class khusus, fitur layanan treatment ( menu 2 )
public class LayananTreatment {

    // akses public ( pertemuan 5 encapsulation )
    public static boolean pilihLayanan(Scanner input, PasienKlinik pasien) {
        // memanggil method dari class MenuKlinik
        MenuKlinik.tampilkanDaftarTreatment();

        // deklarasi variabel dan tipe data ( pertemuan 2 Expression & Operator )
        int pilihTreatment = input.nextInt();
        String layanan = "";
        double harga = 0;

        // switch-case untuk menentukan nama dan harga layanan ( pertemuan 3 Control Statement )
        switch (pilihTreatment) {
            case 1: layanan = "Facial Glowing"; harga = 100000.0; break;
            case 2: layanan = "Laser Acne Treatment"; harga = 250000.0; break;
            case 3: layanan = "Whitening infusion"; harga = 500000.0; break;
            case 4: layanan = "Body Scrub"; harga = 150000.0; break;
            default: 
                System.out.println("Pilihan error.\n"); 
                return false;
        }
        System.out.print("Masukkan Durasi Treatment ( Jam ) : ");
        int durasi = input.nextInt();
        
        // menyimpan data ke objek ( pertemuan 5 encapsulation ) ( setter method )
        pasien.setTreatment(layanan, harga, durasi);
        System.out.println("Treatment berhasil dipilih\n");
        return true;
    }
}