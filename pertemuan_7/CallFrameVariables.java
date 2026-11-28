public class CallFrameVariables {
    public static double hitungKuadrat(double n) {
        double temp;
        temp = n * n;
        return temp;
    }

    public static void main(String[] args) {
        double x = 4.5;
        double y;
        y = hitungKuadrat(x);
        System.out.println("kuadrat dari " + x + " adalah " + y);
    }
}