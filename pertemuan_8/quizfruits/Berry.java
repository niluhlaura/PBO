// class turunan cabang 2 ( hierarchical inheritance )
public class Berry extends Fruits {
    String ciri = "Ukuran Kecil";

    public void infoBerry() {
        infoKategori();
        System.out.println("Ciri Khas : " + ciri);
    }
}