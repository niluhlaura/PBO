import java.util.Scanner;

public class PenentuanHari {
    public static void main(String[] args) {
        Scanner ctk = new Scanner(System.in);

        System.out.print("masukkin kode hari: ");
        int kodeHari = ctk.nextInt();

        // Penggunaan if bertingkat sesuai instruksi soal
        if (kodeHari == 0) {
            System.out.println("hari minggu");
        } else if (kodeHari == 1) {
            System.out.println("hari senin");
        } else if (kodeHari == 2) {
            System.out.println("hari selasa");
        } else if (kodeHari == 3) {
            System.out.println("hari rabu");
        } else if (kodeHari == 4) {
            System.out.println("hari kamis");
        } else if (kodeHari == 5) {
            System.out.println("hari jumat");
        } else if (kodeHari == 6) {
            System.out.println("hari sabtu");
        } else {
            System.out.println("kode hari ga valid");
        }
    }
}