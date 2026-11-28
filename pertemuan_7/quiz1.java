import java.util.Scanner;

class Buku {
    String judul, penerbit;
    int tahunTerbit;

    public Buku(String judul, String penerbit, int tahunTerbit) {
        this.judul = judul;
        this.penerbit = penerbit;
        this.tahunTerbit = tahunTerbit;
    }

    public void tampilan() {
        System.out.println("=== DATA BUKU ===");
        System.out.println("Judul : " + judul);
        System.out.println("Penulis: " + penerbit);
        System.out.println("Tahun Terbit : " + tahunTerbit);
        System.out.println();
    }
}

public class quiz1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== INPUT BUKU ===");
        System.out.print("Judul : ");
        String judul1 = input.nextLine();
        System.out.print("Penulis: ");
        String penerbit1 = input.nextLine();
        System.out.print("Tahun Terbit : ");
        int tahunTerbit1 = input.nextInt();
        input.nextLine();

        System.out.println("=== INPUT BUKU ===");
        System.out.print("Judul : ");
        String judul2 = input.nextLine();
        System.out.print("Penulis: ");
        String penerbit2 = input.nextLine();
        System.out.print("Tahun Terbit :");
        int tahunTerbit2 = input.nextInt();

        Buku buku1 = new Buku(judul1, penerbit1, tahunTerbit1);
        Buku buku2 = new Buku(judul2, penerbit2, tahunTerbit2);

        System.out.println();
        buku1.tampilan();
        buku2.tampilan();
    }
}