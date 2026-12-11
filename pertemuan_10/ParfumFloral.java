// subclass ngewarisi atribut dan method dari superclass 
public class ParfumFloral extends Parfum {

    // atribut 
    private String bungaUtama;
    private String kesanAroma;

    // constructor subclass
    public ParfumFloral(String nama, String tingkatan, int ketahanan, String bungaUtama, String kesanAroma) {
        super(nama, tingkatan, ketahanan);
        this.bungaUtama = bungaUtama;
        this.kesanAroma = kesanAroma;
    }

    // getter, setter untuk atribut ParfumFloral
    public String getBungaUtama() {
        return bungaUtama;
    }
    public void setBungaUtama(String bungaUtama) {
        this.bungaUtama = bungaUtama;
    }
    public String getKesanAroma() {
        return kesanAroma;
    }
    public void setKesanAroma(String kesanAroma) {
        this.kesanAroma = kesanAroma;
    }
    
    // override untuk menampilkan detail parfum floral
    @Override
    public void info() {
        System.out.println("PARFUM FLORAL :" + formatIdentitas());
        System.out.println("bunga         : " + bungaUtama);
        System.out.println("aroma         : " + kesanAroma);
    }

    // override untuk menampilkan deskripsi aroma parfum floral 
    @Override
    public void deskripsiAroma() {
        System.out.println(getNama() + " wanginya lembut dari bunga " + bungaUtama + ", dipakai untuk acara formal.");
    }
}

