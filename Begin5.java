import java.util.Scanner;

public class Begin5 {
    public static void main(String[] args){
        Scanner few = new Scanner(System.in);

        System.out.print("a = ");
        double a = few.nextDouble();
        
        double V = Math.pow(a, 3);
        double S = 6*a*a;

        System.out.println("V = " + V);
        
        System.out.println("S = " + S);
    }
}
