import java.util.Scanner;

public class Begin3 {
    public static void main(String[] args){
    Scanner few = new Scanner(System.in);
    
    System.out.print("a = ");
    double a = few.nextDouble();

    System.out.print("b = ");
    double b = few.nextDouble();

    double S = a*b;
    double P = 2*(a+b);

    System.out.println("S = " + S);
    System.out.println("P = " + P);
    }
}
