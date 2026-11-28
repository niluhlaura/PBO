// class turunan cabang 1 ( hierarchical inheritance )
public class Citrus extends Fruits {
    String ciri = "Kaya Vitamin C";

    public void infoCitrus() {
        infoKategori();
        System.out.println("Ciri Khas : " + ciri);
    }
}