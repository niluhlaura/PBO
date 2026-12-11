// subclass ngewarisi atribut dan method dari superclass 
public class ParfumSweet extends Parfum {

     // Atribut 
    private String bahanManis;
    private int tingkatKemanisan;

    // Constructor subclass
    public ParfumSweet(String nama, String tingkatan, int ketahanan, String bahanManis, int tingkatKemanisan) {
        super(nama, tingkatan, ketahanan);
        this.bahanManis = bahanManis;
        this.tingkatKemanisan = tingkatKemanisan;
    }

    // getter, setter untuk atribut ParfumSweet
    public String getBahanManis() {
        return bahanManis;
    }
    public void setBahanManis(String bahanManis) {
        this.bahanManis = bahanManis;
    }
    public int getTingkatKemanisan() {
        return tingkatKemanisan;
    }
    public void setTingkatKemanisan(int tingkatKemanisan) {
        this.tingkatKemanisan = tingkatKemanisan;
    }

    // override untuk menampilkan detail parfum sweet
    @Override
    public void info() {
        System.out.println("PARFUM SWEET  :" + formatIdentitas());
        System.out.println("bahan         : " + bahanManis);
        System.out.println("tingkat       : " + tingkatKemanisan + "/10");
    }

    // override untuk menampilkan deskripsi aroma parfum sweet
    @Override
    public void deskripsiAroma() {
        System.out.println(getNama() + " wanginya manis " + bahanManis + " dan hangat, dipakai untuk malam hari.");
    }
}