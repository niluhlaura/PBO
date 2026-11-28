public class CallingSequence {
    public static void method2() {
        System.out.println("mulai method 2");
        System.out.println("keluar method 2");
    }

    public static void method1() {
        System.out.println("mulai method 1");
        System.out.println("method 1 memanggil method 2");
        method2();
        System.out.println("keluar method 1");
    }

    public static void main(String[] args) {
        System.out.println("mulai main");
        System.out.println("main memanggil method 1");
        method1();
        System.out.println("keluar main");
    }
}