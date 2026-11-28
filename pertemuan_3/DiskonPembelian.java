import java.util.Scanner;

public class DiskonPembelian {
    public static void main(String[] args) {
        Scanner ctk = new Scanner(System.in);

        System.out.print("masukkin total belanjaan: Rp.");
        double totalBeli = ctk.nextDouble();
        double diskon = 0;

        // Logika if-else, memberi diskon 10% jika transaksi mencapai batas tertentu
        if (totalBeli >= 100000) {
            diskon = 0.1 * totalBeli;
            System.out.println("mendapat diskon 10%");
        } else {
            System.out.println("belum dapatkan diskon buat nominal tersebut.");
        }

        double totalBayar = totalBeli - diskon;
        System.out.println("total yang dibayar : Rp." + totalBayar);
    }
}