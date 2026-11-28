// program utama fruits ( gabungan hierarchical dan multilevel = hybrid )
public class MainFruits {
    public static void main(String[] args) {
        Orange jeruk = new Orange();
        System.out.println("\nDATA BUAH 1 : ");
        jeruk.infoOrange();

        Strawberry stroberi = new Strawberry();
        System.out.println("\nDATA BUAH 2 : ");
        stroberi.infoStrawberry();
    }
}