// program utama person
public class MainPerson {
    public static void main(String[] args) {
        Mahasiswa mhs = new Mahasiswa();
        mhs.nama = "Laura";
        mhs.umur = 19;
        mhs.kampus = "Universitas Esa Unggul";
        mhs.nim = "20250801135";
        mhs.jurusan = "Teknik Informatika";

        System.out.println("\nDATA MAHASISWA : ");
        mhs.infoMahasiswa();
    }
}