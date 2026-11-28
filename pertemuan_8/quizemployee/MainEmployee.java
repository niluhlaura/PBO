// program utama employee
public class MainEmployee {
    public static void main(String[] args) {
        Manager mgr = new Manager();
        System.out.println("\nDATA MANAGER : ");
        mgr.infoPerusahaan();
        System.out.println("Gaji Pokok : Rp " + mgr.salary);
        System.out.println("Tunjangan  : Rp " + mgr.tunjangan);

        Staff stf = new Staff();
        System.out.println("\nDATA STAFF : ");
        stf.infoPerusahaan();
        System.out.println("Gaji Pokok : Rp " + stf.salary);
        System.out.println("Uang Lembur: Rp " + stf.lembur);
    }
}