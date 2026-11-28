public class ReferenceDemo {
    public static void cetakData(String s1, String s2, String s3) {
        System.out.println("data 1: " + s1.toString());
        System.out.println("data 2: " + s2.toString());
        System.out.println("data 3: " + s3.toString());
    }

    public static void main(String[] args) {
        String str1 = new String("Ni Luh Laura");
        String str2 = new String("Teknik Informatika");
        String str3 = new String("Semester 3");

        System.out.println("CETAK REFERENSI :");
        cetakData(str1, str2, str3);
    }
}