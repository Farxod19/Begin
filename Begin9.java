import java.util.Scanner;

public class Begin9 {
    public static void main(String[] args){
        Scanner few = new Scanner(System.in);

        System.out.print("a = ");
        double a = few.nextDouble();

        System.out.print("b = ");
        double b = few.nextDouble();

        double S = Math.sqrt(a*b);

        System.out.println("S = " + S);

    }
}
