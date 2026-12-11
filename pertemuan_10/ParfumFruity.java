// subclass ngewarisi atribut dan method dari superclass 
public class ParfumFruity extends Parfum {
    
    // Atribut 
    private String buahUtama;
    private String waktuPakai;
    
    // Constructor subclass
    public ParfumFruity(String nama, String tingkatan, int ketahanan, String buahUtama, String waktuPakai) {
        super(nama, tingkatan, ketahanan);
        this.buahUtama = buahUtama;
        this.waktuPakai = waktuPakai;
    }

    // getter, setter untuk atribut ParfumFruity
    public String getBuahUtama() {
        return buahUtama;
    }
    public void setBuahUtama(String buahUtama) {
        this.buahUtama = buahUtama;
    }
    public String getWaktuPakai() {
        return waktuPakai;
    }
    public void setWaktuPakai(String waktuPakai) {
        this.waktuPakai = waktuPakai;
    }

    // override untuk menampilkan detail parfum fruity
    @Override
    public void info() {
        System.out.println("PARFUM FRUITY :" + formatIdentitas());
        System.out.println("buah          : " + buahUtama);
        System.out.println("waktu Pakai   : " + waktuPakai);
    }

    // override untuk menampilkan deskripsi aroma parfum fruity
    @Override
    public void deskripsiAroma() {
        System.out.println(getNama() + " wanginya seger dari buah " + buahUtama + " , dipakai untuk.");
    }
}