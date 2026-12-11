import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // input jumlah parfum 
        System.out.print("masukkan jumlah parfum yang ingin diinput : ");
        int jumlah = input.nextInt();
        input.nextLine(); 
        System.out.println();

        // cek apakah jumlah sesuai batas 
        if (jumlah < 2 || jumlah > 3) {
            System.out.println("Jumlah parfum harus minimal 2 dan maksimal 3!");
            input.close();
            return;
        }

        // variabel objek terpisah untuk menampung tiap inputan (tanpa array)
        Parfum parfum1 = null;
        Parfum parfum2 = null;
        Parfum parfum3 = null;

        // perulangan input data parfum 
        for (int i = 1; i <= jumlah; i++) {
            System.out.println("INPUT DATA PARFUM KE" + i + ":");
            System.out.println("Pilih Jenis Parfum:");
            System.out.println("1. Floral :");
            System.out.println("2. Fruity :");
            System.out.println("3. Sweet :");
            System.out.print("Pilihan (1-3): ");
            int pilihan = input.nextInt();
            input.nextLine(); 

            // deklarasi variabel objek sementara ( Polymorphism )
            Parfum parfumPilihan = null;

            if (pilihan == 1) {
                System.out.print("Nama Parfum   : ");
                String nama = input.nextLine();
                System.out.print("Tingkatan     : ");
                String tingkatan = input.nextLine();
                System.out.print("Ketahanan     : ");
                int ketahanan = input.nextInt();
                input.nextLine();
                System.out.print("Bunga Utama   : ");
                String bungaUtama = input.nextLine();
                System.out.print("Kesan Aroma   : ");
                String kesanAroma = input.nextLine();

                // isi objek dengan subclass ParfumFloral
                parfumPilihan = new ParfumFloral(nama, tingkatan, ketahanan, bungaUtama, kesanAroma);

            } else if (pilihan == 2) {
                System.out.print("Nama Parfum   : ");
                String nama = input.nextLine();
                System.out.print("Tingkatan     : ");
                String tingkatan = input.nextLine();
                System.out.print("Ketahanan     : ");
                int ketahanan = input.nextInt();
                input.nextLine();
                System.out.print("Buah Utama    : ");
                String buahUtama = input.nextLine();
                System.out.print("Waktu Pakai   : ");
                String waktuPakai = input.nextLine();

                // objek dengan subclass ParfumFruity
                parfumPilihan = new ParfumFruity(nama, tingkatan, ketahanan, buahUtama, waktuPakai);

            } else if (pilihan == 3) {
                System.out.print("Nama Parfum   : ");
                String nama = input.nextLine();
                System.out.print("Tingkatan     : ");
                String tingkatan = input.nextLine();
                System.out.print("Ketahanan     : ");
                int ketahanan = input.nextInt();
                input.nextLine();
                System.out.print("Bahan Manis   : ");
                String bahanManis = input.nextLine();
                System.out.print("Tingkat Manis : ");
                int tingkatManis = input.nextInt();
                input.nextLine();

                // objek subclass ParfumSweet
                parfumPilihan = new ParfumSweet(nama, tingkatan, ketahanan, bahanManis, tingkatManis);

            } else {
                System.out.println("Pilihan tidak tersedia.");
            }

            // simpan objek ke variabel parfum
            if (i == 1) {
                parfum1 = parfumPilihan;
            } else if (i == 2) {
                parfum2 = parfumPilihan;
            } else if (i == 3) {
                parfum3 = parfumPilihan;
            }

            System.out.println();
        }

        // menampilkan seluruh hasil data parfum 
        System.out.println("HASIL DATA PARFUM");

        if (parfum1 != null) {
            parfum1.info();
            parfum1.deskripsiAroma();
            System.out.println();
        }

        if (parfum2 != null) {
            parfum2.info();
            parfum2.deskripsiAroma();
            System.out.println();
        }

        if (parfum3 != null) {
            parfum3.info();
            parfum3.deskripsiAroma();
            System.out.println();
        }

        input.close();
    }
}