// class buah spesifik 1 ( multilevel dari Citrus )
public class Orange extends Citrus {
    String warna = "Oranye";
    String rasa = "Manis Asam";

    public void infoOrange() {
        System.out.println("Nama Buah : Jeruk");
        infoCitrus();
        System.out.println("Warna     : " + warna);
        System.out.println("Rasa      : " + rasa);
    }
}