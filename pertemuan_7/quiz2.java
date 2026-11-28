class Mahasiswa {
    private String NIM;
    private String nama;
    private double nilaiTugas;
    private double nilaiUTS;
    private double nilaiUAS;

    public Mahasiswa(String NIM, String nama, double nilaiTugas, double nilaiUTS, double nilaiUAS) {
        this.NIM = NIM;
        this.nama = nama;
        setNilaiTugas(nilaiTugas);
        setNilaiUTS(nilaiUTS);
        setNilaiUAS(nilaiUAS);
    }

    public String getNim() { return NIM; }
    public String getNama() { return nama; }
    public double getNilaiTugas() { return nilaiTugas; }
    public double getNilaiUTS() { return nilaiUTS; }
    public double getNilaiUAS() { return nilaiUAS; }

    public void setNilaiTugas(double nilaiTugas) {
        if (nilaiTugas >= 0 && nilaiTugas <= 100) {
            this.nilaiTugas = nilaiTugas;
        } else {
            System.out.println("nilai tugas salah");
        }
    }

    public void setNilaiUTS(double nilaiUTS) {
        if (nilaiUTS >= 0 && nilaiUTS <= 100) {
            this.nilaiUTS = nilaiUTS;
        } else {
            System.out.println("nilai uts salah");
        }
    }

    public void setNilaiUAS(double nilaiUAS) {
        if (nilaiUAS >= 0 && nilaiUAS <= 100) {
            this.nilaiUAS = nilaiUAS;
        } else {
            System.out.println("nilai uas salah");
        }
    }

    public double hitungNilaiAkhir() {
        return (nilaiTugas * 0.3) + (nilaiUTS * 0.3) + (nilaiUAS * 0.4);
    }

    public String tentukanStatus() {
        if (hitungNilaiAkhir() >= 60) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    public void tampilkanData() {
        System.out.println("=== HASIL PENILAIAN MAHASISWA ===");
        System.out.println("NIM         : " + NIM);
        System.out.println("Nama        : " + nama);
        System.out.println("Nilai Tugas : " + (int)nilaiTugas);
        System.out.println("Nilai UTS   : " + (int)nilaiUTS);
        System.out.println("Nilai UAS   : " + (int)nilaiUAS);
        System.out.println();
        System.out.println("Nilai Akhir : " + hitungNilaiAkhir());
        System.out.println("Status      : " + tentukanStatus());
    }
}

public class quiz2 {
    public static void main(String[] args) {
        Mahasiswa m = new Mahasiswa("2026001", "Sinta", 80, 75, 90);
        m.tampilkanData();
    }
}