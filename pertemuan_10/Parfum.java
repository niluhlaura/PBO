// Superclass ( kelas induk ) untuk nyimpan atribut dan identitas parfum
public class Parfum {

    // atribut ( encapsulation )
    private String nama;
    private String tingkatan;
    private int ketahanan;

    // constructor untuk inisial nilai awal pas objek dibuat
    public Parfum(String nama, String tingkatan, int ketahanan) {
        this.nama = nama;
        this.tingkatan = tingkatan;
        this.ketahanan = ketahanan;
    }

    // getter, setter untuk ngambil dan ngubah nilai atribut private
    public String getNama() {
        return nama;
    }
    public void setNama(String nama) {
        this.nama = nama;
    }
    public String getJenisKonsentrasi() {
        return tingkatan;
    }
    public void setJenisKonsentrasi(String jenisKonsentrasi) {
        this.tingkatan = jenisKonsentrasi;
    }
    public int getKetahananJam() {
        return ketahanan;
    }
    public void setKetahananJam(int ketahananJam) {
        this.ketahanan = ketahananJam;
    }
    

    // method protected agar bisa dipanggil subclass
        protected String formatIdentitas() {
        return "\nnama Parfum   : " + nama +
               "\nkonsentrasi   : " + tingkatan +
               "\nketahanan     : " + ketahanan + " jam";
    }

    // method untuk menampilkan info parfum
    public void info() {
        System.out.println("DATA PARFUM  :" + formatIdentitas());
    }

    // method untuk deskripsi aroma
    public void deskripsiAroma() {
        System.out.println("wangi dari " + nama + " punya ciri khas");
    }
}
