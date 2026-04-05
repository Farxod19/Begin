import java.util.Scanner;

public class Begin6 {
    public static void main(String[] args) {
        Scanner few = new Scanner(System.in);

        System.out.print("a = ");
        double a = few.nextDouble();
        System.out.print("b = ");
        double b = few.nextDouble();
        System.out.print("c = ");
        double c = few.nextDouble();

        double V = a*b*c;
        double S = 2*(a*b + b*c + a*c);

        System.out.println("V = " + V);
        System.out.println("S = " + S);
    }
}
