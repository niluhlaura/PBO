public class Soal4 {
    public static void tarikSaldo(int saldo, int jumlah) throws Exception {
        if (jumlah <= 0) {
            throw new Exception("jumlah penarikan harus lebih dari 0");
        } else if (jumlah > saldo) {
            throw new Exception("saldo ga mencukupi");
        }
        
        System.out.println("penarikan berhasil, sisa saldo : " + (saldo - jumlah));
    }

    public static void main(String[] args) {
        try {
            tarikSaldo(50000, 100000);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}