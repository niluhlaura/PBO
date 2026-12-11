// class turunan 1, subclass ( pertemuan 8 inheritance ) ( Hierarchical Inheritance )
public class Therapist extends Person {

    // akses privat ( pertemuan 5 encapsulation )
    // deklarasi variabel dan tipe data ( pertemuan 2 Expression & Operator )
    private String spesialisasi;
    private boolean statusTersedia;

    // akses public ( pertemuan 5 encapsulation )
    // constructor method ( pertemuan 5 encapsulation )
    // constructor superclass ( pertemuan 8 inheritance )
    public Therapist(String nama, String noTelepon, String spesialisasi, boolean statusTersedia) {
        super(nama, noTelepon);
        this.spesialisasi = spesialisasi;
        this.statusTersedia = statusTersedia;
    }

    // mengambil data variabel privat ( pertemuan 5 encapsulation ) ( getter method )
    public String getSpesialisasi() {
        return this.spesialisasi;
    }

    // mengecek status ketersediaan therapist ( pertemuan 5 encapsulation ) ( getter method )
    public boolean isTersedia() {
        return this.statusTersedia;
    }

    // fungsi parameter ( pertemuan 4 function & parameter )
    // mengubah status therapist ( pertemuan 5 encapsulation ) ( setter method )
    public void setTersedia(boolean statusTersedia) {
        this.statusTersedia = statusTersedia;
    }

    // method overriding ( pertemuan 8 inheritance )
    @Override
    public void tampilkanInfo() {
        String status = this.statusTersedia ? "AVAILABLE" : "NO AVAILABLE";
        System.out.println(getNama() + " - Spesialis " + this.spesialisasi + " ( " + status + " )");
    }
}