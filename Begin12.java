import java.util.Scanner;

public class Begin12 {
    public static void main(String[] args) {
        Scanner few = new Scanner(System.in);

        System.out.print("a = ");
        double a = few.nextDouble();
        System.out.print("b = ");
        double b = few.nextDouble();

        double c = Math.sqrt(a*a+b*b);
        double P = a+b+c;

        System.out.println("P = " + P);
    }
}
