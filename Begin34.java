import java.util.Scanner;

public class Begin34 {
    public static void main(String[] args){
        Scanner few = new Scanner(System.in);

        System.out.print("x: ");
        double x = few.nextDouble();
        System.out.print("A: ");
        double a = few.nextDouble();

        System.out.print("y: ");
        double y = few.nextDouble();
        System.out.print("B: ");
        double b = few.nextDouble();

        double S1 = a/x;
        double S2 = b/y;

        System.out.println(" " + x + " kg shokolad " + a + " so'm turadi ");
        System.out.println(" " + y + " kg konfet " + b + " so'm turadi ");

        System.err.println("1 kg shokolad " + S1 + " so'm turadi");
        System.err.println("1 kg konfet " + S2 + " so'm turadi");
    }
}
