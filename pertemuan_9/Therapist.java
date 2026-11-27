// class turunan 1, subclass ( pertemuan 8 inheritance ) ( Hierarchical Inheritance )
public class Therapist extends Person {
    private String spesialisasi;
    private boolean statusTersedia;

    // constructor method ( pertemuan 5 encapsulation )
    // constructor superclass ( pertemuan 8 inheritance )
    public Therapist(String nama, String noTelepon, String spesialisasi, boolean statusTersedia) {
        super(nama, noTelepon);
        this.spesialisasi = spesialisasi;
        this.statusTersedia = statusTersedia;
    }

    public String getSpesialisasi() {
        return this.spesialisasi;
    }

    public boolean isTersedia() {
        return this.statusTersedia;
    }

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