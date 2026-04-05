import java.util.Scanner;

public class Begin7 {
    public static void main(String[] args){
        Scanner few = new Scanner(System.in);

        System.out.print("R = ");
        double r = few.nextDouble();
        double M_PI = 3.14;
        double L = M_PI*r*2;
        double S = M_PI*r*r;

        System.out.println("L = " + L);
        System.out.println("S = " + S);
    }
    
}
