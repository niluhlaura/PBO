import java.util.Scanner;

// class khusus fitur pemilihan layanan treatment ( menu 2 )
public class LayananTreatment {

    public static boolean pilihLayanan(Scanner input, PasienKlinik pasien) {
        MenuKlinik.tampilkanDaftarTreatment();

        int pilihTreatment = input.nextInt();
        String layanan = "";
        double harga = 0;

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
        pasien.setTreatment(layanan, harga, durasi);
        System.out.println("Treatment berhasil dipilih\n");
        return true;
    }
}