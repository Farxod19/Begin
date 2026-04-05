import java.util.Scanner;

public class Begin33 {
    public static void main(String[] args){
        Scanner few = new Scanner(System.in);
        System.out.print("x: ");
        double x = few.nextDouble();

        System.out.print("A: ");
        double a = few.nextDouble();

        double S = a/x;

        System.out.println(" " + x + " kg konfet " + a + " so'm turadi ");
        System.err.println("1 kg konfet " + S + " so'm turadi");
    }
}
