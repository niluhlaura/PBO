// class buah spesifik 2 ( multilevel dari Berry )
public class Strawberry extends Berry {
    String warna = "Merah";
    String rasa = "Asam Segar";

    public void infoStrawberry() {
        System.out.println("Nama Buah : Stroberi");
        infoBerry();
        System.out.println("Warna     : " + warna);
        System.out.println("Rasa      : " + rasa);
    }
}