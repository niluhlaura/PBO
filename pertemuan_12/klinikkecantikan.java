import java.util.InputMismatchException;
import java.util.Scanner;

// program utama
public class klinikkecantikan {

    // deklarasi variabel dan tipe data ( pertemuan 2 Expression & Operator )
    // untuk membuat objek baru dari class ( pertemuan 5 encapsulation )
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        PasienKlinik pasien = new PasienKlinik();  
        int pilihan = 0;
        boolean isRegistered = false, isTreatmentSelected = false;

        // array objek subclass Therapist ( pertemuan 8 inheritance )
        Therapist[] daftarTherapist = {
            new Therapist("Caessa", "081211110001", "Facial & Glowing", true),
            new Therapist("Misel", "081211110002", "Laser & Acne", true),
            new Therapist("Ale", "081211110003", "Whitening & Infusion", true),
            new Therapist("Momon", "081211110004", "Body Spa & Scrub", true)
        };

        // try buat tutup scanner ( pertemuan 11 exception handling )
        try {
            // perulangan do-while ( pertemuan 3 Control Statement )
            do {
                try {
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

                            // objek treatment ( pertemuan 10 polymorphism )
                            Treatment detail = null;
                            String pilihanLayanan = pasien.getNamaLayanan();

                            // cek null layanan ( pertemuan 11 exception handling )
                            if (pilihanLayanan == null) {
                                throw new NullPointerException("Data layanan treatment ga ditemukan!");
                            }

                            // percabangan if-else untuk menentukan treatment yang dipilih ( pertemuan 3 Control Statement ) 
                            // mengisi variabel induk kelas dengan objek subkelas ( pertemuan 10 polymorphism )
                            if (pilihanLayanan.equalsIgnoreCase("Facial Glowing")) {
                                detail = new FacialTreatment("Facial Glowing", "Perawatan Wajah", 100000, "Gold Peel-Off Mask");
                            } else if (pilihanLayanan.equalsIgnoreCase("Laser Acne Treatment")) {
                                detail = new LaserTreatment("Laser Acne Treatment", "Terapi Sinar", 250000, 4);
                            } else if (pilihanLayanan.equalsIgnoreCase("Whitening infusion")) {
                                detail = new InfusionTreatment("Whitening infusion", "Terapi Infus", 500000, 100);
                            } else if (pilihanLayanan.equalsIgnoreCase("Body Scrub")) {
                                detail = new BodyScrubTreatment("Body Scrub", "Perawatan Tubuh", 150000, "Green Tea & Milk");
                            }

                            if (detail != null) {
                                System.out.println("\nINFO DETAIL TREATMENT : ");
                                // memanggil method objek subkelas yang dipilih ( pertemuan 10 polymorphism )
                                detail.info();
                                detail.caraPerawatan();
                                System.out.println();
                            } else {
                                throw new NullPointerException("Detail treatment belum tersedia!");
                            }
                            break;

                        case 4:
                            if (!isRegistered || !isTreatmentSelected) {
                                System.out.println("\nData ga lengkap ( Pilih menu 1 & 2 terlebih dahulu )\n");
                                break;
                            }  
                            StrukPembayaran.cetakNotaPembayaran(pasien);
                            break;
                        case 5:
                            System.out.println("\nTerima kasih\n");
                            break;  
                            
                        default:
                            System.out.println("\nPilihan menu error, pilih menu 1-5\n");
                    }

                // nahan error, salah input huruf ( pertemuan 11 exception handling )
                } catch (InputMismatchException e) {
                    System.out.println("\nError: Pilihan menu harus berupa angka (1-5)!\n");
                    input.nextLine(); 
                    pilihan = 0; 
                
                // nahan error, data kosong ( pertemuan 11 exception handling )
                } catch (NullPointerException e) {
                    System.out.println("\nError (NullPointerException): " + e.getMessage() + "\n");

                // nahan error, data ga valid ( pertemuan 11 exception handling )
                } catch (Exception e) {
                    String namaKelas = e.getClass().getSimpleName();
                    System.out.println("\nNama kelas Exception : " + namaKelas);
                    System.out.println("Pesan : " + e.getMessage() + "\n");
                }
            } while (pilihan != 5);
        } finally {
            input.close();
        }
    }
}