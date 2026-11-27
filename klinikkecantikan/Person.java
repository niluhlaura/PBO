// class induk / superclass ( pertemuan 8 inheritance )
public class Person {

    // akses privat ( pertemuan 5 encapsulation )
    private String nama;
    private String noTelepon;

    // constructor default ( pertemuan 5 encapsulation )
    public Person() {
        this.nama = "-";
        this.noTelepon = "-";
    }

    // constructor berparameter ( pertemuan 4 & 5 )
    public Person(String nama, String noTelepon) {
        this.nama = nama;
        this.noTelepon = noTelepon;
    }

    // setter method ( pertemuan 5 encapsulation )
    public void setDataPerson(String nama, String noTelepon) {
        this.nama = nama;
        this.noTelepon = noTelepon;
    }

    // getter method ( pertemuan 5 encapsulation )
    public String getNama() {
        return this.nama;
    }

    public String getNoTelepon() {
        return this.noTelepon;
    }

    // method superclass ( pertemuan 8 inheritance )
    public void tampilkanInfo() {
        System.out.println("Nama        : " + this.nama);
        System.out.println("No. Telepon : " + this.noTelepon);
    }
}