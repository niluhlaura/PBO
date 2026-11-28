import java.util.Scanner;

public class GanjilGenap {
    public static void main(String[] args) {
        Scanner ctk = new Scanner(System.in);

        System.out.print("Masukkin bilangan: ");
        int bilangan = ctk.nextInt();

        if (bilangan % 2 == 0) {
            System.out.println(bilangan + " bilangan genap");
        } else {
            System.out.println(bilangan + " bilangan ganjil");
        }
    }
}