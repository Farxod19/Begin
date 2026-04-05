import java.util.Scanner;

public class Begin40 {
    public static void main(String[] args) {
        Scanner few = new Scanner(System.in);

        System.out.print("A1 = ");
        double a1 = few.nextDouble();
        System.out.print("B1 = ");
        double b1 = few.nextDouble();
        System.out.print("C1 = ");
        double c1 = few.nextDouble();

        System.out.print("A2 = ");
        double a2 = few.nextDouble();
        System.out.print("B2 = ");
        double b2 = few.nextDouble();
        System.out.print("C2 = ");
        double c2 = few.nextDouble();

        double d = a1*b2-a2*b1;
        double x = (c1*b2-c2*b1)/d;
        double y = (a1*c2-a2*c1)/d;

        System.out.println("x = " + x + "\ny = " + y);


    }
}
