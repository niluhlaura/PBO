import java.util.InputMismatchException;
import java.util.Scanner;

public class Soal5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("masukkin nilai a: ");
                int a = input.nextInt();

                System.out.print("masukkin nilai b : ");
                int b = input.nextInt();

                int hasil = a / b;
                System.out.println("hasil : " + hasil);
                break;
            } catch (InputMismatchException e) {
                System.out.println("input harus berupa angka");
                input.nextLine();
            } catch (ArithmeticException e) {
                System.out.println("gabisa membagi dengan nol");
            } finally {
                System.out.println("proses pengecekan selesai");
            }
        }
    }
}