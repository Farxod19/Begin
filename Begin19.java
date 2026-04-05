import java.util.Scanner;

public class Begin19 {
    public static void main(String[] args){
        Scanner few = new Scanner(System.in);
        System.out.print("x1 = ");
        double x1 = few.nextDouble();

        System.out.print("y1 = ");
        double y1 = few.nextDouble();
        
        System.out.print("x2 = ");
        double x2 = few.nextDouble();
        
        System.out.print("y2 = ");
        double y2 = few.nextDouble();

        double a = Math.abs(x2-x1);
        double b = Math.abs(y2-y1);

        double P = 2*(a+b);
        double S = a*b;

        System.out.println("P = " + P);
        System.out.println("S = " + S);
    }
}
