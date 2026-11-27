import java.util.Scanner;

// program utama
public class klinikkecantikan {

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
            MenuKlinik.tampilkanMenuUtama();
            pilihan = input.nextInt();
            input.nextLine();

            // switch-case ( pertemuan 3 Control Statement )
            switch (pilihan) {

                case 1:
                    if (RegistrasiPasien.jalankanRegistrasi(input, pasien, daftarTherapist)) {
                        isRegistered = true;
                    }
                    break;

                case 2:
                    if (!isRegistered) {
                        System.out.println("\nLakukan registrasi pasien dulu\n");
                        break;
                    }
                    if (LayananTreatment.pilihLayanan(input, pasien)) {
                        isTreatmentSelected = true;
                    }
                    break;

                case 3:
                    if (!isRegistered || !isTreatmentSelected) {
                        System.out.println("\nData ga lengkap ( Pilih menu 1 & 2 terlebih dahulu )\n");
                        break;
                    }  
                    StrukPembayaran.cetakNotaPembayaran(pasien);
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