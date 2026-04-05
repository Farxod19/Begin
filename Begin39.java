import java.util.Scanner;

public class Begin39 {
    public static void main(String[] args) {
        Scanner few = new Scanner(System.in);

        System.out.print("A = ");
        double A = few.nextDouble();
        System.out.print("B = ");
        double B = few.nextDouble();
        System.out.print("C = ");
        double C = few.nextDouble();

        double d=B*B-4*A*C;

        double x1 = (-B + Math.sqrt(d) ) / (2*A);
        double x2 = (-B - Math.sqrt(d) ) / (2*A);

        System.out.println(x1);
        System.out.println(x2);

    }
}
