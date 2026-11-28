import java.util.Scanner;

public class Kerucut {
    public static void main(String[] args) {
        System.out.println("Menghitung Volume dan Luas Kerucut");

        Double r,t,s;
        Double volume, luasPermukaan;

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jari-jari : ");
        r = input.nextDouble();

        System.out.print("Masukkan tinggi : ");
        t = input.nextDouble();

        s = Math.sqrt((r * r) + (t * t));

        volume = (1.0 / 3.0) * Math.PI * r * r * t;

        luasPermukaan = Math.PI * r * (r + s);

        System.out.println("Garis pelukis : " + s);
        System.out.println("Volume kerucut : " + volume);
        System.out.println("Luas Kerucut : " + luasPermukaan);

    }
}