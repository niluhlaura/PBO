// class turunan tingkat 3 ( multilevel inheritance )
public class Mahasiswa extends Student {
    String nim;
    String jurusan;

    public void infoMahasiswa() {
        infoStudent();
        System.out.println("NIM     : " + nim);
        System.out.println("Jurusan : " + jurusan);
    }
}