import java.util.Scanner;

public class BilanganTerbesar {
    public static void main(String[] args) {
        Scanner ctk = new Scanner(System.in);

        System.out.print("masukkin bilangan pertama: ");
        int bil1 = ctk.nextInt();

        System.out.print("masukkin bilangan kedua: ");
        int bil2 = ctk.nextInt();

        if (bil1 > bil2) {
            System.out.println("bilangan terbesar : " + bil1);
        } else {
            System.out.println("Bilangan terbesar : " + bil2);
        }
    }
}